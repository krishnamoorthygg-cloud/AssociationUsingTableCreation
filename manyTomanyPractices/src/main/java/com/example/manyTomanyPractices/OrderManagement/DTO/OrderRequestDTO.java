package com.example.manyTomanyPractices.OrderManagement.DTO;

import java.time.LocalDateTime;
import java.util.List;

import com.example.manyTomanyPractices.Model.Product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestDTO {
  
	private double totalAmount;
	private String status;
	private List<Product> product;
	
}
