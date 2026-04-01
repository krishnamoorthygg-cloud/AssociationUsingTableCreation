package com.example.manyTomanyPractices.CommonViewer.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.manyTomanyPractices.AddressManagement.AddressMapper.AddressMapper;
import com.example.manyTomanyPractices.AddressManagement.DTO.AddressRequestDTO;
import com.example.manyTomanyPractices.AddressManagement.DTO.AddressResponseDTO;
import com.example.manyTomanyPractices.AddressManagement.Repository.AddressRepo;
import com.example.manyTomanyPractices.CommonViewer.DTO.CommonRequestDTO;
import com.example.manyTomanyPractices.CommonViewer.DTO.CommonResponseDTO;
import com.example.manyTomanyPractices.CommonViewer.Mapper.CommonMapper;
import com.example.manyTomanyPractices.Model.Address;
import com.example.manyTomanyPractices.Model.OrderDetails;
import com.example.manyTomanyPractices.Model.Product;
import com.example.manyTomanyPractices.Model.User;
import com.example.manyTomanyPractices.userManagement.DTO.UserResponseDTO;
import com.example.manyTomanyPractices.userManagement.Repository.UserRepo;
import com.example.manyTomanyPractices.userManagement.UserMapper.UserMapper;
@Service
public class CommonService {

	@Autowired
	private UserRepo repo;
	@Autowired
	private AddressRepo addressRepo;
	@Autowired
	private CommonMapper mapper;
	public  CommonResponseDTO savaAll(CommonRequestDTO request) {
		
		User user=mapper.requestDTO(request);
		CommonResponseDTO response=new CommonResponseDTO();
		        response.setName(user.getName());
		        response.setEmail(user.getEmail());
		       Address address= user.getAddress();
		        response.setCity(address.getCity());
		        response.setLoc(address.getLoc());
		        response.setStreet(address.getStreet());
		        address.setUser(user);
		        user.setAddress(address);
		        response.setOrderdate(LocalDateTime.now());
		        OrderDetails order=new  OrderDetails();
		        response.setStatus(order.getStatus());
		      List<OrderDetails> orders= user.getOrder();
		      orders.add(order);
		      user.setOrder(orders);
		      order.setUser(user);
		      Product product=new Product();
		            response.setProductName(product.getName());
		            response.setProductPrice(product.getProductPrice());
		            product.setOrder(orders);
		            List<Product>list=order.getProduct();
		                         list.add(product);
		            order.setProduct(list);
		     return response;
	}
	public UserResponseDTO addDetailsService(int roll, AddressRequestDTO request) {
		User user=repo.findById(roll).orElseThrow(()->new RuntimeException("No Record Found"));
		  Address ad=new Address();
		     ad.setCity(request.getCity());
		     ad.setStreet(request.getStreet());
		     ad.setLoc(request.getLoc());
		        user.setAddress(ad);
		        ad.setUser(user);
		   repo.save(user);
		return  UserMapper.userResponse(user);
	}
	public List<UserResponseDTO> getDetails() {
		 List<User> user= repo.findAll();
	return user.stream().map(UserMapper::userResponse).toList();
		 
	}

}
