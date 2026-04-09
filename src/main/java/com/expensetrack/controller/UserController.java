package com.expensetrack.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expensetrack.dto.AddUserDTO;
import com.expensetrack.dto.UserResponseDTO;
import com.expensetrack.service.UserServiceClass;

import jakarta.validation.Valid;

@CrossOrigin("*")
@RestController
@RequestMapping("/user")
public class UserController {

	private final UserServiceClass service;

	public UserController(UserServiceClass service) {
		super();
		this.service = service;
	}
	
	@PostMapping("/adduser")
	public UserResponseDTO addUser(@Valid @RequestBody AddUserDTO dto) {
		return service.addUser(dto);
	}
}
