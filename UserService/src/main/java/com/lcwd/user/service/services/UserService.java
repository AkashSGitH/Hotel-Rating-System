package com.lcwd.user.service.services;

import com.lcwd.user.service.entities.User;

import java.util.List;

public interface UserService {

    User createUser(User user);

    User getUser(String uid);

    List<User> getAllUsers();

    boolean deleteUser(String uid);

    User updateUser(User user);

}
