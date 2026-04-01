package com.example.manyTomanyPractices.userManagement.UserMapper;

import java.time.LocalDateTime;
import java.util.List;

import com.example.manyTomanyPractices.AddressManagement.DTO.AddressResponseDTO;
import com.example.manyTomanyPractices.CategoryManagment.DTO.CategorgResponseDTO;
import com.example.manyTomanyPractices.Model.Address;
import com.example.manyTomanyPractices.Model.Categorys;
import com.example.manyTomanyPractices.Model.OrderDetails;
import com.example.manyTomanyPractices.Model.Product;
import com.example.manyTomanyPractices.Model.User;
import com.example.manyTomanyPractices.OrderManagement.DTO.OrderResponseDTO;
import com.example.manyTomanyPractices.ProductManagement.DTO.ProductResponseDTO;
import com.example.manyTomanyPractices.userManagement.DTO.UserRequestDTO;
import com.example.manyTomanyPractices.userManagement.DTO.UserResponseDTO;

public class UserMapper {

	
	public static UserResponseDTO userResponse(User user) {
	    UserResponseDTO response = new UserResponseDTO();

	    response.setEmail(user.getEmail());
	    response.setName(user.getName());

	    Address ad = user.getAddress();

	    if (ad != null) {  
	        AddressResponseDTO ob = new AddressResponseDTO();
	        ob.setCity(ad.getCity());
	        ob.setLoc(ad.getLoc());
	        ob.setStreet(ad.getStreet());
           response.setAddress(ob);
	    }
	  List<OrderDetails>order=user.getOrder();
	                    order.stream().forEach(or->{
	        OrderResponseDTO r=new OrderResponseDTO(); 
	                  r.setOrderdate(LocalDateTime.now());
	                  r.setStatus(or.getStatus());
	                  or.setUser(user);
	                  response.setOrder(r);
	                  
	                  });
	             user.setOrder(order);       
                order.stream().forEach(e->{
                	
                List<Product>product=e.getProduct();
                product.forEach(p->{
                	ProductResponseDTO product1=new ProductResponseDTO();
                	          product1.setProductName(p.getName());
                	          product1.setProductPrice(p.getProductPrice());
                	          response.setProduct(product1);
                	          p.setOrder(order);
                	          CategorgResponseDTO cat=new CategorgResponseDTO();
                	          Categorys c=p.getCategory();
                	          cat.setCategoryName(c.getCategoryName());
                	          c.setProduct(product);
                	          p.setCategory(c);
                	          response.setCategory(cat);
                });
                	e.setProduct(product);
                });
                
                
	    return response;
	}
	
	public static User userRequest(UserRequestDTO request)
	{
		User user=new User();
		     user.setEmail(request.getEmail());
		     user.setMobileNumber(request.getMobileNumber());
		     user.setName(request.getName());
		     return user;
	}
}
