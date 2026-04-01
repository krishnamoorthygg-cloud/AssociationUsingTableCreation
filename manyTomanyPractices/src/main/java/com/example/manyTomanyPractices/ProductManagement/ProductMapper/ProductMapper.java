package com.example.manyTomanyPractices.ProductManagement.ProductMapper;

import com.example.manyTomanyPractices.Model.Product;
import com.example.manyTomanyPractices.ProductManagement.DTO.ProductRequestDTO;
import com.example.manyTomanyPractices.ProductManagement.DTO.ProductResponseDTO;

public class ProductMapper {

	public static ProductResponseDTO productResponse(Product product)
	{
		ProductResponseDTO response=new ProductResponseDTO();
		                   response.setProductName(product.getName());
		                   response.setProductPrice(product.getProductPrice());
		                   return response;
	}
	
	public static Product productRequestDTO(ProductRequestDTO request)
	{
		Product product=new Product();
		       product.setName(request.getName());
		       product.setProductPrice(request.getProductPrice());
		       product.setProductQuentity(request.isProductQuentity());
		       return product;
	}
}
