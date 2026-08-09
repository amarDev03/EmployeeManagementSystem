package com.amar.ems.security;

import java.security.Key;
import java.util.Date;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private static final String SECRET_KEY = "mysecretkeymysecretkeymysecretkeymysecretkey";

    private final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    public String generateToken(String username) {

        return Jwts.builder()
        	   .subject(username)
        	   .issuedAt(new Date())
        	   .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
        	   .signWith(key, SignatureAlgorithm.HS256)
        	   .compact();
    }
    
    public String generateRefreshToken(String username) {
    	
    	return Jwts.builder()
    			.subject(username)
    			.issuedAt(new Date())
    			.expiration(new Date(System.currentTimeMillis() + 1000L * 60 * 60 * 24 * 7))
    			.signWith(key,SignatureAlgorithm.HS256)
    			.compact();
    }

    public String extractUsername(String token) {

        Claims claims = Jwts.parser().verifyWith((javax.crypto.SecretKey) key).build().parseSignedClaims(token).getPayload();

        return claims.getSubject();
    }
    
    public boolean isTokenValid(String token, org.springframework.security.core.userdetails.UserDetails userDetails) {

    	String username = extractUsername(token);

    	return username.equals(userDetails.getUsername());
    }
}