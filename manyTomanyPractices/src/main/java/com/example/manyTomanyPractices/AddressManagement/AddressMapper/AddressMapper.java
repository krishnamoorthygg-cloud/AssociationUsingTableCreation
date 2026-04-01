package com.example.manyTomanyPractices.AddressManagement.AddressMapper;

import com.example.manyTomanyPractices.AddressManagement.DTO.AddressRequestDTO;
import com.example.manyTomanyPractices.AddressManagement.DTO.AddressResponseDTO;
import com.example.manyTomanyPractices.Model.Address;

public class AddressMapper {

	public static AddressResponseDTO responseDTO(Address address)
	{
		if (address == null) return null;
		AddressResponseDTO response=new AddressResponseDTO();
		response.setCity(address.getCity());
		response.setLoc(address.getLoc());
		response.setStreet(address.getStreet());
		return response;
	}
	
	public static Address AddressRequest(AddressRequestDTO request)
	{
		if (request == null) return null;
		Address address=new Address();
		        address.setCity(request.getCity());
		        System.out.println(request.getCity());
		        address.setLoc(request.getLoc());
		        address.setStreet(request.getStreet());
		       return address;
	}
}
