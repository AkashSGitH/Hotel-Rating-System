package com.lcwd.rating.service.ratingservice.service;

import com.lcwd.rating.service.ratingservice.entities.Rating;

import java.util.List;

public interface RatingService {

    // create rating
    Rating createRating(Rating rating);

    // get all ratings
    List<Rating> getAllRatings();

    // get all by userId
    List<Rating> getRatingsByUserId(String userId);

    // get all by hotelId
    List<Rating> getRatingsByHotelId(String hotelId);
}
