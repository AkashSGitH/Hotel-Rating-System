package com.lcwd.hotel.service.hotelservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/staffs")
public class StaffController {

    @GetMapping("/allstaff")
    public ResponseEntity<List<String>> getAllStaff() {
        List<String> staffs = Arrays.asList("Abhijit", "Siddharth", "Vandana", "Arjun");
        return new ResponseEntity<>(staffs, HttpStatus.OK);
    }

}
