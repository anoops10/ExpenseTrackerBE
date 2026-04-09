package com.expensetrack.service;

import com.expensetrack.dto.AddUserDTO;
import com.expensetrack.dto.LoginRequestDTO;
import com.expensetrack.dto.LoginResponseDTO;
import com.expensetrack.dto.UserResponseDTO;
import com.expensetrack.pojo.User;

public interface UserServiceDAO {

	UserResponseDTO addUser(AddUserDTO user);
	UserResponseDTO findUser(int uId);
	LoginResponseDTO loginResponse(LoginRequestDTO request);
	
}
