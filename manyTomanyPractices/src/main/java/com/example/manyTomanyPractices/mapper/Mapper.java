package com.example.manyTomanyPractices.mapper;

import java.time.LocalDateTime;
import java.util.List;


import com.example.manyTomanyPractices.Model.Address;
import com.example.manyTomanyPractices.Model.Categorys;
import com.example.manyTomanyPractices.Model.OrderDetails;
import com.example.manyTomanyPractices.Model.Product;
import com.example.manyTomanyPractices.Model.User;
import com.example.manyTomanyPractices.OrderManagement.DTO.OrderRequestDTO;
import com.example.manyTomanyPractices.ProductManagement.DTO.ProductRequestDTO;
import com.example.manyTomanyPractices.userManagement.DTO.UserRequestDTO;
import com.example.manyTomanyPractices.userManagement.DTO.UserResponseDTO;

public class Mapper {

	
	public static UserResponseDTO response(User user)
	{
		UserResponseDTO response=new UserResponseDTO();
		                response.setEmail(user.getEmail());
		                response.setName(user.getName());
		                return response;
	}
//	public static User RequestDTO(UserRequestDTO request)
//	{
//		User user=new User();
//		     user.setAddress(request.getAddress());
//		     user.setEmail(request.getEmail());
//		     user.setMobileNumber(request.getMobileNumber());
//		     user.setName(request.getName());
//		     
//		     return user;
//	}
	
	public static OrderDetails orderRequestDTO(OrderRequestDTO req)
	{
		OrderDetails order=new OrderDetails();
		              order.setOrderdate(LocalDateTime.now());
		              order.setStatus(req.getStatus());
		              order.setTotalAmount(req.getTotalAmount());
		            return order;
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
