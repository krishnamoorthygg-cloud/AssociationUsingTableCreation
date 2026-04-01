package com.example.manyTomanyPractices.CommonViewer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.manyTomanyPractices.AddressManagement.DTO.AddressRequestDTO;
import com.example.manyTomanyPractices.CommonViewer.DTO.CommonRequestDTO;
import com.example.manyTomanyPractices.CommonViewer.DTO.CommonResponseDTO;
import com.example.manyTomanyPractices.CommonViewer.service.CommonService;
import com.example.manyTomanyPractices.Model.User;
import com.example.manyTomanyPractices.userManagement.DTO.UserResponseDTO;

@RestController
public class CommonController {

	@Autowired
	private CommonService service;
	@PostMapping("/savaAll")
	public CommonResponseDTO savaAll(@RequestBody CommonRequestDTO request)
	{
		return service.savaAll(request);
	}
//	@PostMapping("/addDetailsService")
//	public UserResponseDTO addDetailsService(@RequestParam int roll,@RequestBody AddressRequestDTO request)
//	{
//		return service. addDetailsService(roll,request);
//	}
	@GetMapping("/getDetails")
	public List<UserResponseDTO> getDetails()
	{
		return service.getDetails();
	}
}
