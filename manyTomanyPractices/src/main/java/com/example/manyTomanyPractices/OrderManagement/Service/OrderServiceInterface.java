package com.example.manyTomanyPractices.OrderManagement.Service;

import java.util.List;

import com.example.manyTomanyPractices.AddressManagement.DTO.AddressRequestDTO;
import com.example.manyTomanyPractices.Model.OrderDetails;
import com.example.manyTomanyPractices.OrderManagement.DTO.OrderRequestDTO;
import com.example.manyTomanyPractices.OrderManagement.DTO.OrderResponseDTO;

public interface OrderServiceInterface {

	OrderRequestDTO addOrder(int roll,OrderRequestDTO request);

	String cancelOrder(int roll, int orderId);

	List<OrderResponseDTO> getOrder();

	String upadteOrder(int userId, int orderId, OrderRequestDTO order);

}
