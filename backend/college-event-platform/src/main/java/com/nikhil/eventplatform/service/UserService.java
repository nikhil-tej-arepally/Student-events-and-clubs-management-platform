package com.nikhil.eventplatform.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nikhil.eventplatform.entity.User;
import com.nikhil.eventplatform.exception.ResourceNotFoundException;
import com.nikhil.eventplatform.repository.UserRepository;

@Service
public class UserService {
	 private final UserRepository userRepository;

	    public UserService(
	            UserRepository userRepository ) {
	        this.userRepository = userRepository;
	    }
	    
	    

	    public User saveUser(User user) {
	        return userRepository.save(user);
	    }

	    public List<User> getAllUsers() {
	        return userRepository.findAll();
	    }

	    public User getUserById(Long id) {

	        return userRepository.findById(id)
	                .orElseThrow(() ->
	                        new ResourceNotFoundException(
	                                "User not found"));
	}

}
