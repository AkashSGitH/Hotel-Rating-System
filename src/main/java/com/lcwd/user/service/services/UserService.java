package com.lcwd.user.service.services;

import com.lcwd.user.service.entities.User;

import java.util.List;

public interface UserService {

    public User createUser(User user);

    public User getUser(String uid);

    public List<User> getAllUsers();

    public boolean deleteUser(String uid);

    public User updateUser(User user);

}
