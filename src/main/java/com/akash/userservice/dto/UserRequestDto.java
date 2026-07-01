package com.akash.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;



@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDto {

	@NotBlank(message = "Name is required")
	private String name;
	
	@NotBlank(message="email is required")
	@Email(message = "email is required")
	private String email;
	
	@Size(min=5,message = "password must be atleast 5 character")
	private String password;
	
	@NotBlank(message="Role is reqiured")
	private String role;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	
	
}
