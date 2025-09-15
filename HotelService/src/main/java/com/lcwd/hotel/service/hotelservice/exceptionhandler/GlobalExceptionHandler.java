package com.lcwd.hotel.service.hotelservice.exceptionhandler;

import com.lcwd.hotel.service.hotelservice.exceptions.ResourceNotFoundException;
import com.lcwd.hotel.service.hotelservice.payloads.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleResourceNotFoundException(ResourceNotFoundException rnfe) {
//        String errorMessage = rnfe.getMessage();
//        ApiResponse apiResponse = ApiResponse.builder()
//                .message(errorMessage)
//                .success(false)
//                .httpStatus(HttpStatus.BAD_REQUEST)
//                .build();

        Map<String, Object> map = new HashMap<>();
        map.put("message", rnfe.getMessage());
        map.put("status", HttpStatus.NOT_FOUND);
        map.put("success", false);
        return new ResponseEntity<>(map, HttpStatus.NOT_FOUND);
    }

}
