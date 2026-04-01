package com.example.manyTomanyPractices.AddressManagement.Service;

import java.util.List;

import com.example.manyTomanyPractices.AddressManagement.DTO.AddressRequestDTO;
import com.example.manyTomanyPractices.AddressManagement.DTO.AddressResponseDTO;


public interface AddressServiceInterface {

	AddressRequestDTO add(int roll, AddressRequestDTO a);

	List<AddressResponseDTO> getAddress();

	String updateAddress(int userId, AddressRequestDTO request);

	String deleteAddress(int userId, int addressId);

}
