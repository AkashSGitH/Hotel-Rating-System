package com.lcwd.hotel.service.hotelservice.service;

import com.lcwd.hotel.service.hotelservice.entities.Hotel;

import java.util.List;

public interface HotelService {

    Hotel createHotel(Hotel hotel);

    Hotel getHotelById(String hotelId);

    List<Hotel> getAllHotels();

    Hotel updateHotel(String hotelId);

    void deleteHotel(String hotelId);

}
