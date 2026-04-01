package com.example.manyTomanyPractices.OrderManagement.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.manyTomanyPractices.Model.OrderDetails;
import com.example.manyTomanyPractices.OrderManagement.DTO.OrderRequestDTO;
import com.example.manyTomanyPractices.OrderManagement.DTO.OrderResponseDTO;
import com.example.manyTomanyPractices.OrderManagement.Service.OrderServiceInterface;

@RestController
public class OrderController {
    
	@Autowired
	private OrderServiceInterface service;
	@PostMapping("/placedOrder")
	public OrderRequestDTO addOrder(@RequestParam int roll,@RequestBody OrderRequestDTO request)
	{
		return service.addOrder(roll,request);
	}
	
	@DeleteMapping("/cancelOrder")
	public String cancelOrder(@RequestParam int roll,@RequestParam int orderId)
	{
		return service.cancelOrder(roll,orderId);
	}
	@GetMapping("/getOrder")
	public List<OrderResponseDTO> getOrder()
	{
		return service. getOrder();
	}
	@PutMapping("/upadteOrder")
	public String upadteOrder(@RequestParam int userId,@RequestParam int orderId,@RequestBody OrderRequestDTO order)
	{
		return service.upadteOrder(userId,orderId,order);
	}
}
