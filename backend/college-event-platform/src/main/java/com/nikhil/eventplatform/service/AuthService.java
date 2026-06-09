package com.nikhil.eventplatform.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.nikhil.eventplatform.config.JwtUtil;
import com.nikhil.eventplatform.dto.LoginRequest;
import com.nikhil.eventplatform.dto.LoginResponse;
import com.nikhil.eventplatform.dto.RegisterRequest;
import com.nikhil.eventplatform.dto.UserResponse;
import com.nikhil.eventplatform.entity.Role;
import com.nikhil.eventplatform.entity.User;
import com.nikhil.eventplatform.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder;
    
    private final JwtUtil jwtUtil;

    public AuthService(
            UserRepository userRepository,
            BCryptPasswordEncoder passwordEncoder, JwtUtil jwtUtil) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil=jwtUtil;
    }

    public UserResponse register(
            RegisterRequest request) {

        if(userRepository.findByEmail(
                request.getEmail()).isPresent()) {

            throw new RuntimeException(
                    "Email already exists");
        }

        User user = new User();

        user.setName(request.getName());

        user.setEmail(request.getEmail());

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()));

        user.setRole(Role.STUDENT);

        User savedUser =
                userRepository.save(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole().name()
        );
    }
        
        public LoginResponse login(LoginRequest request) {
        	User user=userRepository.findByEmail(request.getEmail()).orElseThrow(()-> new RuntimeException("Invalid email or password"));
        	
        	boolean passwordMatches=passwordEncoder.matches(request.getPassword(), user.getPassword());
        	if(!passwordMatches) {
        		throw new RuntimeException(
                        "Invalid email or password");
            }

        	String token =
        	        jwtUtil.generateToken(
        	                user.getId(),
        	                user.getEmail(),
        	                user.getRole());
            return new LoginResponse(token);
        
        
    }
}