package com.jobconnect.service;

import com.jobconnect.entity.User;

public interface UserService {

    User registerUser(User user);

    User loginUser(String email, String password);
}