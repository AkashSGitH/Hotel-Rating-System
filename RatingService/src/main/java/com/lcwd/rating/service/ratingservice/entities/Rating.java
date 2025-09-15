package com.lcwd.rating.service.ratingservice.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document
public class Rating {

    @Id
    private String ratingId;
    private String userId;
    private String hotelId;
    private float rating; // out of 5
    private String feedback;
}

