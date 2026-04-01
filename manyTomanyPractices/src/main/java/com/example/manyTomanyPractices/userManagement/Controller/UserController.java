package com.example.manyTomanyPractices.userManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.example.manyTomanyPractices.Model.User;
import com.example.manyTomanyPractices.userManagement.DTO.UserRequestDTO;
import com.example.manyTomanyPractices.userManagement.DTO.UserResponseDTO;
import com.example.manyTomanyPractices.userManagement.Service.UserServiceInterface;

@RestController
public class UserController {

	@Autowired
	private UserServiceInterface service;
	@PostMapping("/addUser")
	public UserResponseDTO addUser(@RequestBody UserRequestDTO request)
	{
		return service.addUser(request);
	}
	@GetMapping("/getUser")
	public List<UserResponseDTO> getUser()
	{
		return service.getUser();
	}
	@GetMapping("/")
	public List<User> getlistUser()
	{
		return service.getlistUser();
	}
	@PutMapping("/updateUser")
	public String updateUser(@RequestParam int userId,@RequestBody UserRequestDTO request)
	{
		return service.updateUser(userId,request);
	}
	@DeleteMapping("/deleteUser")
	public String delete(@RequestParam int userId)
	{
		return service.delete(userId);
	}
}
