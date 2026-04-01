package com.example.manyTomanyPractices.OrderManagement.OrderMapper;

import java.time.LocalDateTime;

import com.example.manyTomanyPractices.Model.OrderDetails;
import com.example.manyTomanyPractices.OrderManagement.DTO.OrderRequestDTO;
import com.example.manyTomanyPractices.OrderManagement.DTO.OrderResponseDTO;

public class OrderMapper {

	public static OrderResponseDTO orderResponse(OrderDetails order)
	{
		OrderResponseDTO response=new OrderResponseDTO();
		                 response.setOrderdate(order.getOrderdate());
		                 response.setStatus(order.getStatus());
		                 return response;
	}
	public static OrderDetails OrderRequest(OrderRequestDTO request)
	{
		OrderDetails order=new OrderDetails();
		             order.setOrderdate(LocalDateTime.now());
		             order.setStatus(request.getStatus());
		             order.setTotalAmount(request.getTotalAmount());
		             return order;
	}
}
