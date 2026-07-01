package com.akash.userservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.akash.userservice.security.JwtService;

@RestController
@RequestMapping("/test")
public class TestController {

	@Autowired
	private JwtService jwtService;
	
	@GetMapping
	public String testJwt() {
		return jwtService.generateToken("akash@gmail.com");
	}
	
}
