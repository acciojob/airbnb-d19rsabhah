package com.driver.repository;

import com.driver.model.User;

import java.util.HashMap;
import java.util.Map;

public class UserRepository {

    // aadhar -> User
    private final Map<Integer, User> userDb = new HashMap<>();

    public void addUser(User user) {
        if (user == null) return;
        userDb.put(user.getaadharCardNo(), user);
    }

    public User findUserByAadhar(int aadhar) {
        return userDb.get(aadhar);
    }

    public boolean existsByAadhar(int aadhar) {
        return userDb.containsKey(aadhar);
    }
}
