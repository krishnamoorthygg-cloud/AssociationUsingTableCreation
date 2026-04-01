package com.example.manyTomanyPractices.CategoryManagment.Service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.example.manyTomanyPractices.CategoryManagment.DTO.CategorgResponseDTO;
import com.example.manyTomanyPractices.CategoryManagment.DTO.CategoryRequestDTO;
import com.example.manyTomanyPractices.Model.Categorys;

public interface CategoryServiceInterface {

	ResponseEntity<CategorgResponseDTO> addCategory(String request);

	List<CategorgResponseDTO> getCategorys();

	String updatedCategoty(int productId, String categoryName);

	String deleteCategory(int productId, int categoryID);

	String delete(int categoryId);

	String joinCategory(int productId, int cate);

	
}
