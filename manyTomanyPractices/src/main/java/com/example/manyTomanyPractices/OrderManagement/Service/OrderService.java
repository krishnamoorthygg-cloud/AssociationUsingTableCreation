package com.example.manyTomanyPractices.OrderManagement.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.manyTomanyPractices.Model.OrderDetails;
import com.example.manyTomanyPractices.Model.User;
import com.example.manyTomanyPractices.OrderManagement.DTO.OrderRequestDTO;
import com.example.manyTomanyPractices.OrderManagement.DTO.OrderResponseDTO;
import com.example.manyTomanyPractices.OrderManagement.OrderMapper.OrderMapper;
import com.example.manyTomanyPractices.OrderManagement.Repository.OrderRepo;
import com.example.manyTomanyPractices.userManagement.Repository.UserRepo;


@Service
public class OrderService implements OrderServiceInterface {

	@Autowired
	private UserRepo userRepo;
	@Autowired
	private OrderRepo repo;
	@Override
	public OrderRequestDTO addOrder(int roll,OrderRequestDTO request) {
		User user=userRepo.findById(roll).orElseThrow(()->new RuntimeException("No record found"));
		     List<OrderDetails> or=new ArrayList<>();
		               OrderDetails order=new OrderDetails();     
		                  order.setStatus(request.getStatus());
		                  order.setTotalAmount(request.getTotalAmount());
		                  order.setOrderdate(LocalDateTime.now());
		                 or.add(order);
		                 user.setOrder(or);
		                 order.setUser(user);
		                 userRepo.save(user);
		                return request;
	}
	@Override
	public String cancelOrder(int roll, int orderId) {
		User user= userRepo.findById(roll).orElseThrow(()->new RuntimeException("No Record Found"));
		       OrderDetails or=repo.findById(orderId).orElseThrow(()->new RuntimeException("No Record Found"));
		      user.getOrder().remove(or);
		      or.setUser(null);
		     userRepo.save(user);
		return "Successfully Cancelled...";
	}
	@Override
	public List<OrderResponseDTO> getOrder() {
		   List<OrderDetails> listOrder=repo.findAll();
		   return listOrder.stream().map(OrderMapper::orderResponse).toList();
	}
	@Override
	public String upadteOrder(int userId, int orderId,OrderRequestDTO orders) {
		   User user=userRepo.findById(userId).orElseThrow(()->new RuntimeException("No Record Found"));
		       OrderDetails order=repo.findById(orderId).orElseThrow(()-> new RuntimeException("No Record Found"));
		           OrderDetails newOrder= OrderMapper.OrderRequest(orders);
		                         order.setOrderdate(newOrder.getOrderdate());
		                         order.setStatus(newOrder.getStatus());
		                         order.setTotalAmount(newOrder.getTotalAmount());
		     List<OrderDetails>listOrder=user.getOrder();
		                       listOrder.add(order);
		                       order.setUser(user);
		                       user.setOrder(listOrder);
		                       userRepo.save(user);
		              return "updated successfully...";
	}

}
