package com.expensetrack.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.expensetrack.dto.AddUserDTO;
import com.expensetrack.dto.LoginRequestDTO;
import com.expensetrack.dto.LoginResponseDTO;
import com.expensetrack.dto.UserResponseDTO;
import com.expensetrack.pojo.User;
import com.expensetrack.repository.UserRepository;

@Service
public class UserServiceClass implements UserServiceDAO {

	private final UserRepository repo;
	
	public UserServiceClass(UserRepository repo) {
		super();
		this.repo = repo;
	}

	@Override
	public UserResponseDTO addUser(AddUserDTO newUser) {
		User user = mapToEntity(newUser);
		User savedUser = repo.save(user);
		return mapToDTO(savedUser);
	}
	
	@Override
	public UserResponseDTO findUser(int uId) {
		User user= repo.findById(uId)
				.orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
		return mapToDTO(user);
	}
	
	public User mapToEntity(AddUserDTO newUser) {
		User user= new User();
		user.setEmail(newUser.getEmail());
		user.setName(newUser.getName());
		user.setPassword(newUser.getPassword());
		user.setUserName(newUser.getUserName());
		return user;
	}
	
	public UserResponseDTO mapToDTO(User newUser) {
		UserResponseDTO userDTO= new UserResponseDTO();
		userDTO.setuId(newUser.getuId());
		userDTO.setEmail(newUser.getEmail());
		userDTO.setName(newUser.getName());
		userDTO.setUserName(newUser.getUserName());
		return userDTO;
	}

	@Override
	public LoginResponseDTO loginResponse(LoginRequestDTO request) {
		User user = repo.findByUserName(request.getUserName()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "User Not Found, Please Register"));
		if(!request.getPassword().equals(user.getPassword())) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid Password");
		}
		LoginResponseDTO dto= new LoginResponseDTO();
		dto.setUserName(user.getUserName());
		dto.setuId(user.getuId());
		dto.setLoggedIn(true);
		return dto;
	}

	

}
