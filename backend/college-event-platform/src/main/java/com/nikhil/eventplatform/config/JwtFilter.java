package com.nikhil.eventplatform.config;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.nikhil.eventplatform.service.CustomUserDetailsService;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    private final CustomUserDetailsService userDetailsService;

    public JwtFilter(
            JwtUtil jwtUtil,
            CustomUserDetailsService userDetailsService) {

        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {
    	
    	System.out.println("JWT Filter Running");

        String authHeader =
                request.getHeader("Authorization");
        
        System.out.println(authHeader);

        if (authHeader != null
                && authHeader.startsWith("Bearer ")) {

            String token =
                    authHeader.substring(7);

            try {

                String email =
                        jwtUtil.extractEmail(token);
                System.out.println("Email = " + email);

                if (email != null
                        && SecurityContextHolder
                        .getContext()
                        .getAuthentication() == null) {

                    UserDetails userDetails =
                            userDetailsService
                                    .loadUserByUsername(
                                            email);
                    
                    System.out.println(
                            "Authorities = "
                            + userDetails.getAuthorities());

                    if (jwtUtil.validateToken(
                            token,
                            userDetails.getUsername())) {

                        UsernamePasswordAuthenticationToken
                                authentication =

                                new UsernamePasswordAuthenticationToken(

                                        userDetails,

                                        null,

                                        userDetails
                                                .getAuthorities());

                        SecurityContextHolder
                                .getContext()
                                .setAuthentication(
                                        authentication);
                    
                    }
                }

            } catch (Exception e) {

                System.out.println(
                        "Invalid JWT Token");
            }
        }

        filterChain.doFilter(
                request,
                response);
    }
}