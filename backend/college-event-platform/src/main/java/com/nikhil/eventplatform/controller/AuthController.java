package com.nikhil.eventplatform.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nikhil.eventplatform.dto.LoginRequest;
import com.nikhil.eventplatform.dto.LoginResponse;
import com.nikhil.eventplatform.dto.RegisterRequest;
import com.nikhil.eventplatform.dto.UserResponse;
import com.nikhil.eventplatform.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	private final AuthService authService;
	
	public AuthController(AuthService authService) {
		this.authService=authService;
	}
	
	@PostMapping("/register")
	public UserResponse register(@Valid @RequestBody RegisterRequest request) {
		
		return authService.register(request);
		
	}
	
	@PostMapping("/login")
	public LoginResponse login(

	        @RequestBody
	        LoginRequest request) {

	    return authService.login(
	            request);
	}
	

}
