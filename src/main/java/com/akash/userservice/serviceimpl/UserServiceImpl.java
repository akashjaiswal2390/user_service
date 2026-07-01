package com.akash.userservice.serviceimpl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.akash.userservice.dto.LoginRequestDto;
import com.akash.userservice.dto.LoginResponseDto;
import com.akash.userservice.dto.UserRequestDto;
import com.akash.userservice.dto.UserResponseDto;
import com.akash.userservice.entity.BlacklistedToken;
import com.akash.userservice.entity.Role;
import com.akash.userservice.entity.User;
import com.akash.userservice.exception.UserAlreadyExistsException;
import com.akash.userservice.repository.BlacklistedTokenRepository;
import com.akash.userservice.repository.UserRepository;
import com.akash.userservice.security.JwtService;
import com.akash.userservice.service.UserService;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private JwtService jwtService;
	
	@Autowired
	private UserRepository repository;
	
	@Autowired
	private BlacklistedTokenRepository blacklistedTokenRepository;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Override
	public String saveUser(UserRequestDto  dto) {
		
		if(repository.existsByEmail(dto.getEmail())) {
			throw new UserAlreadyExistsException("Email Already exist");
		}
		
		User user=new  User();
		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.valueOf(dto.getRole()));
		repository.save(user);
		
		return "user save successfully";
	}

	@Override
	public LoginResponseDto loginuser(LoginRequestDto dto) {

		User user = repository.findByEmail(dto.getEmail()).orElseThrow(()->new RuntimeException("User Not FOund"));
		
		boolean matches = passwordEncoder.matches(dto.getPassword(), user.getPassword());
		
		if(!matches) {
			throw new RuntimeException("Invalid Password");
		}
		
		String token = jwtService.generateToken(user.getEmail());
		return new LoginResponseDto(token);
	}

	@Override
	public List<User> getAllUsers() {

		List<User> findAll = repository.findAll();
		return findAll;
	}

	@Override
	public UserResponseDto currentUser() {

	    Authentication authentication =
	            SecurityContextHolder.getContext().getAuthentication();

	    User user = (User) authentication.getPrincipal();

	    UserResponseDto dto =
	            new UserResponseDto(
	                    user.getName(),
	                    user.getEmail(),
	                    user.getRole().toString()
	            );

	    return dto;
	}

	@Override
	public String logout(String token) {
		BlacklistedToken blacklistedToken=new BlacklistedToken();
		blacklistedToken.setToken(token);
		
		
		blacklistedTokenRepository.save(blacklistedToken);
		return "Logout Successfully";
	}

}
