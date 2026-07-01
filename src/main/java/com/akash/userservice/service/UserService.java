package com.akash.userservice.service;

import java.util.List;

import com.akash.userservice.dto.LoginRequestDto;
import com.akash.userservice.dto.LoginResponseDto;
import com.akash.userservice.dto.UserRequestDto;
import com.akash.userservice.dto.UserResponseDto;
import com.akash.userservice.entity.User;

public interface UserService {
	String saveUser(UserRequestDto dto);
	LoginResponseDto loginuser(LoginRequestDto dto);
	List<User> getAllUsers();
	UserResponseDto currentUser();  
	String logout(String token);
}
