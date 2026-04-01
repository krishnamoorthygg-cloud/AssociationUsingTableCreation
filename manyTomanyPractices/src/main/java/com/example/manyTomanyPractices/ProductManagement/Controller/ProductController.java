package com.example.manyTomanyPractices.ProductManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.manyTomanyPractices.Model.Product;
import com.example.manyTomanyPractices.ProductManagement.DTO.ProductRequestDTO;
import com.example.manyTomanyPractices.ProductManagement.DTO.ProductResponseDTO;
import com.example.manyTomanyPractices.ProductManagement.Service.ProductServiceInterface;

@RestController
public class ProductController {

	@Autowired
	private ProductServiceInterface service;
	@PostMapping("/addProduct")
	public ProductRequestDTO addProduct(@RequestParam int roll,@RequestParam int orderId,@RequestBody ProductRequestDTO product)
	{
		return service.addProduct(roll,orderId,product);
	}
	
	@GetMapping("/getProduct")
	public List<ProductResponseDTO> getProduct()
	{
		return service.getProduct();
	}
	@PutMapping("/updatedProduct")
	public String updatedProduct(@RequestParam int userId,@RequestParam int orderId,@RequestParam int productId,@RequestBody ProductRequestDTO request)
	{
		return service.updatedProduct(userId,orderId,productId,request);
	}
	@DeleteMapping("/deteletProduct")
	public String deteletProduct(@RequestParam int orderId,@RequestParam int productId)
	{
		return service.deteletProduct(orderId,productId);
	}
}
