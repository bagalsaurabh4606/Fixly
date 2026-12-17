package com.servicebookingmanagemenet.fixly.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

//to register the user on db
 

public class RegisterRequest {

@NotBlank(message = "First name is required")
@Size(max=50 , message="First name can not excced 50 characters")
private String firstName;

@NotBlank(message="Last name is required")
@Size(max=50 , message="Last name cannot excced 50 characters")
private String lastName;

@NotBlank(message="Email is required")
@Email(message="please enter valid email address")
@Size(max=100 , message="email address cannot excced 100 characters")
private String email;

@NotBlank(message="password is required")
@Size(min=8 , max=72,message="password must be between 8 and 72 characters")
private String password;


@Size(max=15 , message="phone number cannot excced 15 characters")
private String phone;
public String getFirstName() {
	return firstName;
}
public void setFirstName(String firstName) {
	this.firstName = firstName;
}
public String getLastName() {
	return lastName;
}
public void setLastName(String lastName) {
	this.lastName = lastName;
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
public String getPhone() {
	return phone;
}
public void setPhone(String phone) {
	this.phone = phone;
}




}
