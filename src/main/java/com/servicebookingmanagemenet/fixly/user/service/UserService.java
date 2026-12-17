package com.servicebookingmanagemenet.fixly.user.service;

import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.servicebookingmanagemenet.fixly.user.dto.RegisterRequest;
import com.servicebookingmanagemenet.fixly.user.dto.UserResponse;
import com.servicebookingmanagemenet.fixly.user.entity.Role;
import com.servicebookingmanagemenet.fixly.user.entity.User;
import com.servicebookingmanagemenet.fixly.user.repository.UserRepository;


@Service
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	public  UserService(UserRepository userRepository ,PasswordEncoder passwordEncoder ) {
		this.userRepository=userRepository;
		this.passwordEncoder=passwordEncoder;
	}
	
	
	@Transactional
	
	public UserResponse registerUser(RegisterRequest request) {
		
		//check whether email is allready exits
		if(userRepository.existsByEmail(request.getEmail())) {
			throw new IllegalArgumentException("Email allready registered");
		}
		
		//create new user
		
		User user= new User();
		user.setFirstName(request.getFirstName());
		user.setLastName(request.getLastName());
		user.setEmail(request.getEmail());
		user.setPhone(request.getPhone());
		
		//hash password
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		
		//Assign role from backend
		
		user.setRole(Role.CUSTOMER);
		user.setActive(true);
		
		
		//save user
		User savedUser = userRepository.save(user);
		
		//return safe response
        return new UserResponse(
                savedUser.getId(),
                savedUser.getFirstName(),
                savedUser.getLastName(),
                savedUser.getEmail(),
                savedUser.getPhone(),
                savedUser.getRole()
            );
		
		
	}
}
