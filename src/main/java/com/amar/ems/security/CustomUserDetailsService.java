package com.amar.ems.security;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.amar.ems.entity.User;
import com.amar.ems.service.UserService;
import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserService userService;

    public CustomUserDetailsService(UserService userService) {
    	
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userService.getUserByUsername(username);

        if (user == null) {
        	
            throw new UsernameNotFoundException("User not found");
        }

        	return 
        	new org.springframework.security.core.userdetails.User(user.getUsername(),user.getPassword(),List.of(
        	new SimpleGrantedAuthority(user.getRole())));
    }
}