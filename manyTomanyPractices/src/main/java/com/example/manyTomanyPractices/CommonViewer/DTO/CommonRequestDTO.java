package com.example.manyTomanyPractices.CommonViewer.DTO;



import com.example.manyTomanyPractices.AddressManagement.DTO.AddressRequestDTO;
import com.example.manyTomanyPractices.CategoryManagment.DTO.CategoryRequestDTO;
import com.example.manyTomanyPractices.OrderManagement.DTO.OrderRequestDTO;
import com.example.manyTomanyPractices.ProductManagement.DTO.ProductRequestDTO;
import com.example.manyTomanyPractices.userManagement.DTO.UserRequestDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommonRequestDTO {

	private UserRequestDTO userRequest;
	private AddressRequestDTO AddressRequest;
	private OrderRequestDTO orderRequest;
	private ProductRequestDTO productRequest;
	private CategoryRequestDTO CatRequest;
}
