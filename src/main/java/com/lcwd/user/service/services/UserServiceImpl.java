package com.lcwd.user.service.services;

import com.lcwd.user.service.entities.User;
import com.lcwd.user.service.exceptions.ResourceNotFoundException;
import com.lcwd.user.service.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepo;

    @Autowired
    public UserServiceImpl(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public User createUser(User user) {
        String uid = UUID.randomUUID().toString();
        user.setUid(uid);
        return userRepo.save(user);
    }

    @Override
    public User getUser(String uid) {
        // can change the return type to Optional<User>
        return userRepo.findById(uid).orElseThrow(() -> new ResourceNotFoundException("No user in database with id : " + uid));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public boolean deleteUser(String uid) {
        User user = getUser(uid);
        if (user != null) {
            userRepo.delete(user);
            return true;
        }
        return false;
    }

    @Override
    public User updateUser(User user) {
        User updatedUser = userRepo.save(user);
        return updatedUser;
    }
}
