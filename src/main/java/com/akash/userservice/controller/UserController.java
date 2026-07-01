package com.akash.userservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.akash.userservice.dto.LoginRequestDto;
import com.akash.userservice.dto.LoginResponseDto;
import com.akash.userservice.dto.UserRequestDto;
import com.akash.userservice.dto.UserResponseDto;
import com.akash.userservice.entity.User;
import com.akash.userservice.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	
	@PostMapping("/save")
	public String saveUser(@Valid @RequestBody UserRequestDto  dto) {
		
		return userService.saveUser(dto);
	}
	
	@PostMapping("/login")
	public LoginResponseDto loginUser(@RequestBody LoginRequestDto dto) {
		return userService.loginuser(dto);
	}
	@GetMapping("/profile")
	public String profile() {
		
		Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
		User user = (User)authentication.getPrincipal();
	    return user.getEmail();
	}
	@GetMapping("/allUsers")
	public List<User>getAllUsers(){
		return userService.getAllUsers();
	}
	@GetMapping("/me")
	public UserResponseDto  currentUser() {
		return userService.currentUser();
	}
	@GetMapping("/admin")
	public String admin() {
	    return "Welcome Admin";
	}
	@PostMapping("/logout")
	public String logout(HttpServletRequest request) {

	    String authHeader = request.getHeader("Authorization");

	    String token = authHeader.substring(7);

	    return userService.logout(token);
	}

}
