package com.nikhil.eventplatform.config;

import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.nikhil.eventplatform.entity.Role;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    private Key getSigningKey() {

        return Keys.hmacShaKeyFor(
                secret.getBytes());
    }

    public String generateToken(
            Long userId,
            String email,
            Role role) {

        return Jwts.builder()

                .subject(email)

                .claim(
                        "userId",
                        userId)

                .claim(
                        "role",
                        role.name())

                .issuedAt(
                        new Date())

                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + expiration))

                .signWith(
                        getSigningKey())

                .compact();
    }
    public String extractEmail(
            String token) {

        return extractClaims(token)
                .getSubject();
    }

    public String extractRole(
            String token) {

        return extractClaims(token)
                .get(
                        "role",
                        String.class);
    }

    private Claims extractClaims(
            String token) {

        return Jwts.parser()

                .verifyWith(
                        (javax.crypto.SecretKey)
                                getSigningKey())

                .build()

                .parseSignedClaims(
                        token)

                .getPayload();
    }

    public boolean validateToken(
            String token,
            String email) {

        return extractEmail(token)
                .equals(email);
    }
}