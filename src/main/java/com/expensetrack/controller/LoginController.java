package com.expensetrack.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expensetrack.dto.LoginRequestDTO;
import com.expensetrack.dto.LoginResponseDTO;
import com.expensetrack.service.UserServiceClass;

import jakarta.servlet.http.HttpSession;

@RestController
@CrossOrigin("*")
public class LoginController {

	private final UserServiceClass service;

	public LoginController(UserServiceClass service) {
		super();
		this.service = service;
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequestDTO req, HttpSession session){
		LoginResponseDTO resp = service.loginResponse(req);
		session.setAttribute("USER", resp);
		return ResponseEntity.ok(resp);
	}
	
	@PostMapping("/logout")
	public ResponseEntity<?> logout(HttpSession session){
	session.invalidate();
	return ResponseEntity.ok().body("logout successfull");
	}
}
