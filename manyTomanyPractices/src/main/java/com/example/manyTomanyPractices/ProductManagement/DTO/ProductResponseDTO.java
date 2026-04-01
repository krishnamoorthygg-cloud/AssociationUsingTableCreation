package com.example.manyTomanyPractices.ProductManagement.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDTO {
	private String productName;
	private double productPrice;
}
