package com.lcwd.user.service.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    private String uid;

    private String name;
    private String email;
    private String about;

    // other user properties

    @Transient // directs hibernate to not store it in database, bcoz we will get this from rating service ms
    private List<Rating> ratings = new ArrayList<Rating>();
}
