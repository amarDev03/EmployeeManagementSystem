package com.amar.ems.service.impl;

import org.springframework.stereotype.Service;

import com.amar.ems.entity.User;
import com.amar.ems.repository.UserRepository;
import com.amar.ems.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {

        this.userRepository = userRepository;
    }

    @Override
    public User saveUser(User user) {

        return userRepository.save(user);
    }

    @Override
    public User getUserByUsername(String username) {

        return userRepository.findByUsername(username).orElse(null);
    }

    @Override
    public User getUserByEmail(String email) {

        return userRepository.findByEmail(email).orElse(null);
    }
}