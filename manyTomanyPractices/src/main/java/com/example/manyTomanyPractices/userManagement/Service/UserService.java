package com.example.manyTomanyPractices.userManagement.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.manyTomanyPractices.AddressManagement.AddressMapper.AddressMapper;
import com.example.manyTomanyPractices.AddressManagement.DTO.AddressResponseDTO;
import com.example.manyTomanyPractices.CategoryManagment.CategoryMapper.CategoryMapper;
import com.example.manyTomanyPractices.CategoryManagment.DTO.CategorgResponseDTO;
import com.example.manyTomanyPractices.Model.Address;
import com.example.manyTomanyPractices.Model.Categorys;
import com.example.manyTomanyPractices.Model.OrderDetails;
import com.example.manyTomanyPractices.Model.Product;
import com.example.manyTomanyPractices.Model.User;
import com.example.manyTomanyPractices.OrderManagement.DTO.OrderResponseDTO;
import com.example.manyTomanyPractices.OrderManagement.OrderMapper.OrderMapper;
import com.example.manyTomanyPractices.ProductManagement.DTO.ProductResponseDTO;
import com.example.manyTomanyPractices.ProductManagement.ProductMapper.ProductMapper;
import com.example.manyTomanyPractices.mapper.Mapper;
import com.example.manyTomanyPractices.userManagement.DTO.UserRequestDTO;
import com.example.manyTomanyPractices.userManagement.DTO.UserResponseDTO;
import com.example.manyTomanyPractices.userManagement.Repository.UserRepo;
import com.example.manyTomanyPractices.userManagement.UserMapper.UserMapper;


@Service
public class UserService implements UserServiceInterface {

	@Autowired
	private UserRepo repo;
	@Override
	public UserResponseDTO addUser(UserRequestDTO request) {
		User user=UserMapper.userRequest(request);
		      repo.save(user);
		return Mapper.response(user);
	}
	@Override
	public List<UserResponseDTO> getUser() {
		List<UserResponseDTO> userRes=new ArrayList<>();
	
		List<User>user=repo.findAll();
		user.forEach(e->{
			UserResponseDTO addDTO=new UserResponseDTO();
			addDTO.setEmail(e.getEmail());
			addDTO.setName(e.getName());
			Address address=e.getAddress();
			if(address!=null)
			{
				addDTO.setAddress(AddressMapper.responseDTO(address));
			}
			
			List<OrderDetails> order=e.getOrder();
			       order.forEach(r->{
			    addDTO.setOrder(OrderMapper.orderResponse(r));
			  List<Product>product=  r.getProduct();
			            product.forEach(p->{
			            addDTO.setProduct(ProductMapper.productResponse(p));
			          Categorys cat=p.getCategory();
			                   cat.setProduct(product);
			                   p.setCategory(cat);
			                   System.out.println(cat.getCategoryName());
			                   addDTO.setCategory(CategoryMapper.categoryResponse(cat));
			         
			            });
			            
			       });
			       userRes.add(addDTO);
		});
		     
		return userRes;
	}
	@Override
	public List<User> getlistUser() {
		
		return repo.findAll();
	}
	@Override
	public String updateUser(int userId, UserRequestDTO request) {
		     User user=repo.findById(userId).get();
		          user.setEmail(request.getEmail());
		          user.setMobileNumber(request.getMobileNumber());
		          user.setName(request.getName());
		          repo.save(user);
		return "successfully updated...";
	}
	@Override
	public String delete(int userId) {
		User user= repo.findById(userId).get();
		repo.delete(user);
		return "Successfully Deleted..";
	}

}
