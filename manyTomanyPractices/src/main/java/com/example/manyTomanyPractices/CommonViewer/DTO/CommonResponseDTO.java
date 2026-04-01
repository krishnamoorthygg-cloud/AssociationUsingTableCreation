package com.example.manyTomanyPractices.CommonViewer.DTO;

import java.time.LocalDateTime;

import com.example.manyTomanyPractices.AddressManagement.DTO.AddressResponseDTO;
import com.example.manyTomanyPractices.CategoryManagment.DTO.CategorgResponseDTO;
import com.example.manyTomanyPractices.OrderManagement.DTO.OrderResponseDTO;
import com.example.manyTomanyPractices.ProductManagement.DTO.ProductResponseDTO;
import com.example.manyTomanyPractices.userManagement.DTO.UserResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommonResponseDTO {
	private String name;
	private String email;
	private String street;
	private String city;
	private String loc;
	private LocalDateTime orderdate;
	private String status;
	private String productName;
	private double productPrice;
}

	
