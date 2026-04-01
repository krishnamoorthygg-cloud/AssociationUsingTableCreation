package com.example.manyTomanyPractices.userManagement.Service;

import java.util.List;


import com.example.manyTomanyPractices.Model.User;
import com.example.manyTomanyPractices.userManagement.DTO.UserRequestDTO;
import com.example.manyTomanyPractices.userManagement.DTO.UserResponseDTO;

public interface UserServiceInterface {

	UserResponseDTO addUser(UserRequestDTO request);

	List<UserResponseDTO> getUser();

	List<User> getlistUser();

	String updateUser(int userId, UserRequestDTO request);

	String delete(int userId);

}
