package com.lcwd.user.service.services;

import com.lcwd.user.service.entities.Hotel;
import com.lcwd.user.service.entities.Rating;
import com.lcwd.user.service.entities.User;
import com.lcwd.user.service.exceptions.ResourceNotFoundException;
import com.lcwd.user.service.externalservices.HotelService;
import com.lcwd.user.service.repositories.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepo;

    private final RestTemplate restTemplate;

    private final HotelService hotelService;


    private final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    public UserServiceImpl(UserRepository userRepo,
                           RestTemplate restTemplate,
                           HotelService hotelService) {
        this.userRepo = userRepo;
        this.restTemplate = restTemplate;
        this.hotelService = hotelService;
    }

    @Override
    public User createUser(User user) {
        String uid = UUID.randomUUID().toString();
        user.setUid(uid);
        return userRepo.save(user);
    }

    @Override
    public User getUser(String uid) {

        User user = userRepo.findById(uid).orElseThrow(() -> new ResourceNotFoundException("No user in database with id : " + uid));

        // fetch the ratings by the above user from the RATING-SERVICE
        // this is the url : http://localhost:8083/api/v1/ratings/af6c5770-8937-49aa-83db-584d953e1841
        // to do this we have different ways 1. RestTemplate 2. FeignClients

        Rating[] ratingsByUser = restTemplate.getForObject(
                "http://RATINGSERVICE/api/v1/ratings/" + user.getUid(), Rating[].class //change to User.class
        );

        List<Rating> ratingsList = Arrays.stream(ratingsByUser).toList();

        ratingsList.stream().map(rating -> {
            // api call to the hotel service to get the hotel
//            URI uri = URI.create("http://HOTEL-SERVICE/api/v1/hotels/" + rating.getHotelId());
//
//            ResponseEntity<Hotel> hotelEntity = restTemplate.getForEntity(
//                    uri, Hotel.class
//            );
//            Hotel hotel = hotelEntity.getBody();

            Hotel hotel = hotelService.getHotel(rating.getHotelId());

            // set the hotel to rating
            rating.setHotel(hotel);
            // return the rating
            return rating;
        }).collect(Collectors.toList());

        user.setRatings(ratingsList);

        return user;
    }

    @Override
    public List<User> getAllUsers() {
        List<User> allUsers = userRepo.findAll();

        allUsers.forEach(user -> {
                    Rating[] ratingsByUser = restTemplate.getForObject(
                            "http://RATINGSERVICE/api/v1/ratings/" + user.getUid(), Rating[].class
                    );      // calling the other microservices in this style makes it machine and port dependent;
                            // we need to make it dynamic by just calling the NAME of the microservice

                    List<Rating> ratingsList = Arrays.stream(ratingsByUser).toList();

                    ratingsList.stream().map(rating -> {
                        // api call to the hotel service to get the hotel
                        URI uri = URI.create("http://HOTEL-SERVICE/api/v1/hotels/" + rating.getHotelId());

                        ResponseEntity<Hotel> hotelEntity = restTemplate.getForEntity(
                                uri, Hotel.class
                        );

                        Hotel hotel = hotelEntity.getBody();

                        // set the hotel to rating
                        rating.setHotel(hotel);
                        // return the rating
                        return rating;
                    }).toList();

                    user.setRatings(ratingsList);
                }
        );

        return allUsers;
    }

    @Override
    public boolean deleteUser(String uid) {
        User user = getUser(uid);
        if (user != null) {
            userRepo.delete(user);
            return true;
        }
        return false;
    }

    @Override
    public User updateUser(User user) {
        User updatedUser = userRepo.save(user);
        return updatedUser;
    }
}
