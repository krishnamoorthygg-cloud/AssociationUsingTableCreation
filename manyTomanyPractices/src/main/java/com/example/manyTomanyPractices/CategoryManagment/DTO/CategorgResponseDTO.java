package com.example.manyTomanyPractices.CategoryManagment.DTO;

import java.util.List;

import org.springframework.http.HttpStatusCode;

import com.example.manyTomanyPractices.ProductManagement.DTO.ProductResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategorgResponseDTO {
	private String categoryName;
	
}
