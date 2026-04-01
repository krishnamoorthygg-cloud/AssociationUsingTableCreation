package com.example.manyTomanyPractices.CategoryManagment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.manyTomanyPractices.CategoryManagment.DTO.CategorgResponseDTO;
import com.example.manyTomanyPractices.CategoryManagment.DTO.CategoryRequestDTO;
import com.example.manyTomanyPractices.CategoryManagment.Service.CategoryServiceInterface;
import com.example.manyTomanyPractices.Model.Categorys;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
public class CategoryController {

	@Autowired
	private CategoryServiceInterface service;
	@PostMapping("/addcatgorysdatails")
	public ResponseEntity<CategorgResponseDTO> addCategory(@RequestParam String request)
	{
		return service.addCategory(request);
	}
	
	@GetMapping("/getCategorys")
	public List<CategorgResponseDTO>getCategorys()
	{
		return service.getCategorys();
	}
	@PutMapping("/updatedCategoty")
	public String updatedCategoty(@RequestParam int productId,@RequestParam String categoryName)
	{
		return service.updatedCategoty(productId,categoryName);
	}
	@DeleteMapping("/deleteCategory")
	public String deleteCategory(@RequestParam int productId,@RequestParam int categoryID)
	{
		return service.deleteCategory(productId,categoryID);
	}
	@DeleteMapping("/delete")
	public String delete(@RequestParam int categoryId)
	{
		return service.delete(categoryId);
	}
	@PostMapping("/joinTable")
	public String joinCategory(@RequestParam int productId,@RequestParam int cate)
	{
		return service.joinCategory(productId,cate);
	}
}
