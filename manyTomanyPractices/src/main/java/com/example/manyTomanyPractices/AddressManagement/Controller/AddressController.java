package com.example.manyTomanyPractices.AddressManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.manyTomanyPractices.AddressManagement.DTO.AddressRequestDTO;
import com.example.manyTomanyPractices.AddressManagement.DTO.AddressResponseDTO;
import com.example.manyTomanyPractices.AddressManagement.Service.AddressServiceInterface;
import com.example.manyTomanyPractices.Model.Address;

@RestController
public class AddressController {

	@Autowired
	AddressServiceInterface service;
	@PostMapping("/addAddress")
	public AddressRequestDTO add(@RequestParam int userId,@RequestBody AddressRequestDTO a)
	{
		return service.add(userId,a);
	}
	
	@GetMapping("/getAddress")
	public List<AddressResponseDTO> getAddress()
	{
		return service.getAddress();
	}
	
	@PutMapping("/updateAddress")
	public String updateAddress(@RequestParam int userId,@RequestBody AddressRequestDTO request)
	{
		return service.updateAddress(userId,request);
	}
	
	@DeleteMapping("/deleteAddress")
	public String deleteAddress(@RequestParam int userId,@RequestParam int addressId)
	{
		return service.deleteAddress(userId,addressId);
	}
}
