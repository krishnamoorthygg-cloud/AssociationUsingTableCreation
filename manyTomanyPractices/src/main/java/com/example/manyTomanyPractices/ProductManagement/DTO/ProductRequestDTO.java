package com.example.manyTomanyPractices.ProductManagement.DTO;

import com.example.manyTomanyPractices.Model.Categorys;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequestDTO {

	private String name;
	private double productPrice;
	private boolean productQuentity;
	
}
