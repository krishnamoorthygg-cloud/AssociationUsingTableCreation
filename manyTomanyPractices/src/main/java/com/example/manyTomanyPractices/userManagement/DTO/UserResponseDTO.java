package com.example.manyTomanyPractices.userManagement.DTO;

import com.example.manyTomanyPractices.AddressManagement.DTO.AddressResponseDTO;
import com.example.manyTomanyPractices.CategoryManagment.DTO.CategorgResponseDTO;
import com.example.manyTomanyPractices.OrderManagement.DTO.OrderResponseDTO;
import com.example.manyTomanyPractices.ProductManagement.DTO.ProductResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDTO {

	private String name;
	private String email;
	private AddressResponseDTO address;
	private OrderResponseDTO order;
	private ProductResponseDTO product;
	private CategorgResponseDTO category;
	
}
