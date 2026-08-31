package com.amar.ems.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import com.amar.ems.filter.JwtAuthenticationFilter;

@EnableMethodSecurity
@Configuration
public class SecurityConfig {

    private final UserDetailsService userDetailsService;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(
    		
    		UserDetailsService userDetailsService, JwtAuthenticationFilter jwtAuthenticationFilter) {

        	this.userDetailsService = userDetailsService;
        	this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

         http.csrf(csrf -> csrf.disable())
        .sessionManagement(session ->session
        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)) 
        .authorizeHttpRequests(auth -> auth
        .requestMatchers(
        		"/",
        		"/login.html",
        		"/register.html",
        		"/forgot-password.html",
        		"/dashboard.html",
        		"/employee.html",
        		"/add-employee.html",
        		"/update-employee.html",
        		"/css/**",
        		"/js/**",
        		"/uploads/**",
        		"/api/employees/photo/**",
        		"/api/auth/**",
        		"/api/password/**",
        		"/swagger-ui/**",
        		"/swagger-ui.html",
        		"/v3/api-docs/**",
        		"/v3/api-docs",
        		"/webjars/**")
        .permitAll()
        .requestMatchers(HttpMethod.POST, "/api/employees**").hasRole("ADMIN")
        .requestMatchers(HttpMethod.PUT, "/api/employees**").hasRole("ADMIN")
        .requestMatchers(HttpMethod.DELETE, "/api/employees**").hasRole("ADMIN")
        .requestMatchers(HttpMethod.GET, "/api/employees**").hasAnyRole("ADMIN","USER")
        .anyRequest().authenticated())
        .authenticationProvider(authenticationProvider())
        .addFilterBefore(jwtAuthenticationFilter,UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
    	
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(userDetailsService);

        authProvider.setPasswordEncoder(passwordEncoder());

        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(
    		
            AuthenticationConfiguration config) throws Exception {

        return config.getAuthenticationManager();
    }
}