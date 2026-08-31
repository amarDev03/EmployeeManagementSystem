package com.amar.ems.service;

import com.amar.ems.entity.User;

public interface UserService {

    User saveUser(User user);

    User getUserByUsername(String username);

    User getUserByEmail(String email);
}