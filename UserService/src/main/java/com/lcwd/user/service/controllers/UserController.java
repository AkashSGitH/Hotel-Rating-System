package com.lcwd.user.service.controllers;

import com.lcwd.user.service.entities.User;
import com.lcwd.user.service.services.UserService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    private Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // create user
    @PostMapping("/")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User savedUser = userService.createUser(user);
        return new ResponseEntity<User>(savedUser, HttpStatus.CREATED);
    }

    // get a single user
    @CircuitBreaker(name = "ratingHotelCircuitBreaker", fallbackMethod = "ratingHotelFallBack")
    @GetMapping("/{uid}")
    public ResponseEntity<User> getUser(@PathVariable String uid) {
        User user = userService.getUser(uid);
        return new ResponseEntity<User>(user, HttpStatus.OK);
    }

    // creating a fallback method for the getUser method and will be triggered by ratingHotelCircuitBreaker;
    // use the same name for the method from the attribute value passed for fallbackMethod
    public ResponseEntity<User> ratingHotelFallBack(String uid, Exception e) {
        logger.info("Fallback method is executed since the service is down : ", e.getMessage());
        User user = new User();
        user.setUid(uid);
        user.setName("dummy");
        user.setEmail("dummy@email.com");
        user.setAbout("This is some random stuff about the dummy user");

        return new ResponseEntity<>(user, HttpStatus.OK);
    }


    // get all users
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> allUsers = userService.getAllUsers();
        return new ResponseEntity<List<User>>(allUsers, HttpStatus.OK);
    }
}
