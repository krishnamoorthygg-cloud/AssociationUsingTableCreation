package com.example.manyTomanyPractices.ProductManagement.Service;

import java.util.List;

import com.example.manyTomanyPractices.Model.Product;
import com.example.manyTomanyPractices.ProductManagement.DTO.ProductRequestDTO;
import com.example.manyTomanyPractices.ProductManagement.DTO.ProductResponseDTO;

public interface ProductServiceInterface {

	ProductRequestDTO addProduct(int roll,int orderId, ProductRequestDTO product);

	List<ProductResponseDTO> getProduct();

	String updatedProduct(int userId, int orderId, int productId, ProductRequestDTO request);

	String deteletProduct(int orderId, int productId);

}
