package com.example.manyTomanyPractices.CommonViewer.Mapper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.manyTomanyPractices.AddressManagement.AddressMapper.AddressMapper;
import com.example.manyTomanyPractices.CategoryManagment.CategoryMapper.CategoryMapper;
import com.example.manyTomanyPractices.CommonViewer.DTO.CommonRequestDTO;
import com.example.manyTomanyPractices.CommonViewer.DTO.CommonResponseDTO;
import com.example.manyTomanyPractices.Model.Address;
import com.example.manyTomanyPractices.Model.Categorys;
import com.example.manyTomanyPractices.Model.OrderDetails;
import com.example.manyTomanyPractices.Model.Product;
import com.example.manyTomanyPractices.Model.User;
import com.example.manyTomanyPractices.OrderManagement.OrderMapper.OrderMapper;
import com.example.manyTomanyPractices.ProductManagement.ProductMapper.ProductMapper;
import com.example.manyTomanyPractices.mapper.Mapper;
import com.example.manyTomanyPractices.userManagement.Repository.UserRepo;
import com.example.manyTomanyPractices.userManagement.UserMapper.UserMapper;
@Component
public class CommonMapper {

	@Autowired
	private UserRepo repo;
	
	public  User requestDTO(CommonRequestDTO request)
	{
		User user=UserMapper.userRequest(request.getUserRequest());
		Address address=AddressMapper.AddressRequest(request.getAddressRequest());
		Categorys cate=CategoryMapper.categoryRequest(request.getCatRequest());
		OrderDetails order=OrderMapper.OrderRequest(request.getOrderRequest());
		Product product=ProductMapper.productRequestDTO(request.getProductRequest());
		address.setUser(user);
		user.setAddress(address);
		List<OrderDetails>listOrder=new ArrayList<>();
		listOrder.add(order);
		user.setOrder(listOrder);
		
		List<Product>listProduct=new ArrayList<>();
		listProduct.add(product);
		order.setUser(user);
		order.setProduct(listProduct);
		product.setOrder(listOrder);
		product.setCategory(cate);
		cate.setProduct(listProduct);
		repo.save(user);
		return user;
	}
//	public CommonResponseDTO respoonseDTO(User User)
//	{
//		CommonResponseDTO response=new CommonResponseDTO();
//		                  response.setUserResponse(UserMapper.userResponse(User));
//		              Address address=User.getAddress();
//		              response.setAddressResponse(AddressMapper.responseDTO(address));
//		              OrderDetails details=new OrderDetails();
//		         List<OrderDetails> order=new ArrayList<>();
//		                            order.add(details);
//		                            
//	}
	
}
