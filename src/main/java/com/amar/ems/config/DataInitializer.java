package com.amar.ems.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.amar.ems.entity.User;
import com.amar.ems.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(UserRepository userRepository,PasswordEncoder passwordEncoder) {

        return args -> {

            if (userRepository.findByUsername("Amar").isEmpty()) {

                User user = new User();
                user.setName("Amar Goswami");
                user.setUsername("Amar");
                user.setPassword(passwordEncoder.encode("8171"));
                user.setRole("ROLE_ADMIN");
                userRepository.save(user);

                System.out.println("✅ Default Admin Created");
            }

        };
    }
}