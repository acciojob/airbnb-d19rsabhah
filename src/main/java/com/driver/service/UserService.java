package com.driver.service;

import com.driver.model.User;
import com.driver.repository.UserRepository;

public class UserService {

    private final UserRepository userRepository;

    public UserService() {
        this.userRepository = new UserRepository();
    }

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Integer addUser(User user) {
        if (user == null) return null;
        userRepository.addUser(user);
        return user.getaadharCardNo();
    }

    public boolean exists(int aadhar) {
        return userRepository.existsByAadhar(aadhar);
    }
}
