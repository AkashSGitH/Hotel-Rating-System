package com.lcwd.rating.service.ratingservice.controllers;

import com.lcwd.rating.service.ratingservice.entities.Rating;
import com.lcwd.rating.service.ratingservice.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/ratings")
public class RatingController {

    private final RatingService ratingService;

    @Autowired
    public RatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    // create request
    @PostMapping("/registerRating")
    public ResponseEntity<Rating> addRating(@RequestBody Rating rating) {
        Rating savedRating = ratingService.createRating(rating);
        return new ResponseEntity<>(savedRating, HttpStatus.CREATED);
    }

    // retrieve ratings based on userId
    @GetMapping("/{userId}")
    public ResponseEntity<List<Rating>> getRating(@PathVariable String userId) {
        List<Rating> allRatingsByUser = ratingService.getRatingsByUserId(userId);
        return new ResponseEntity<>(allRatingsByUser, HttpStatus.OK);
    }

    // retrieve ratings based on hotelId
    @GetMapping("/hotels/{hotelId}")
    public ResponseEntity<List<Rating>> getRatingByHotelId(@PathVariable String hotelId) {
        List<Rating> allRatingsByHotel = ratingService.getRatingsByHotelId(hotelId);
        return new ResponseEntity<>(allRatingsByHotel, HttpStatus.OK);
    }
}
