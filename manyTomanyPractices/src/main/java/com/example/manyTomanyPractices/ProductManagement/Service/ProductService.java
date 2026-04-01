package com.example.manyTomanyPractices.ProductManagement.Service;

import java.awt.desktop.UserSessionEvent;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.manyTomanyPractices.Model.OrderDetails;
import com.example.manyTomanyPractices.Model.Product;
import com.example.manyTomanyPractices.Model.User;
import com.example.manyTomanyPractices.OrderManagement.Repository.OrderRepo;
import com.example.manyTomanyPractices.ProductManagement.DTO.ProductRequestDTO;
import com.example.manyTomanyPractices.ProductManagement.DTO.ProductResponseDTO;
import com.example.manyTomanyPractices.ProductManagement.ProductMapper.ProductMapper;
import com.example.manyTomanyPractices.ProductManagement.Repository.ProductRepo;
import com.example.manyTomanyPractices.userManagement.Repository.UserRepo;



@Service
public class ProductService implements ProductServiceInterface {

	@Autowired
	private UserRepo user;
	@Autowired
	private OrderRepo orderrepo;
	@Autowired
	private ProductRepo repo;
	@Override
	public ProductRequestDTO addProduct(int roll, int orderId, ProductRequestDTO product) {
		
		User use=user.findById(roll).orElseThrow(()->new RuntimeException("No Recored Found"));
		 OrderDetails r=orderrepo.findById(orderId).orElseThrow(()->new RuntimeException("No Record Found"));
		List<OrderDetails>order= use.getOrder();
		                   order.add(r);
		        List<Product>  pr=r.getProduct();
		                   r.setProduct(pr); 
		              Product products=new Product();
		              products.setProductPrice(product.getProductPrice());
		              products.setName(product.getName());
		              products.setProductQuentity(product.isProductQuentity());
		              pr.add(products);
		              products.setOrder(order);
		              orderrepo.save(r);
		        return product;
	}
	@Override
	public List<ProductResponseDTO> getProduct() {
		List<Product> product=repo.findAll();
		           return product.stream().map(ProductMapper::productResponse).toList();
		
	}
	@Override
	public String updatedProduct(int userId, int orderId,int productId, ProductRequestDTO request) {
		User users=user.findById(userId).orElseThrow(()->new RuntimeException("No Record Found"));
		OrderDetails order=orderrepo.findById(orderId).orElseThrow(()->new RuntimeException("No Record Found"));
		Product product=repo.findById(productId).orElseThrow(()->new RuntimeException("No Record Found"));
		product.setName(request.getName());
		product.setProductPrice(request.getProductPrice());
		product.setProductQuentity(request.isProductQuentity());
		List<OrderDetails> listorder=product.getOrder();
		                   listorder.add(order);
		 List<Product>listProduct=order.getProduct();
		 listProduct.add(product);
		      orderrepo.save(order);
		return "Successfully Updated....";
	}
	@Override
	public String deteletProduct(int orderId, int productId) {
		OrderDetails order= orderrepo.findById(orderId).orElseThrow(()->new RuntimeException("No Recored Found"));
		Product product=repo.findById(productId).orElseThrow(()->new RuntimeException("No Recored Found"));
		   List<Product>listProduct=order.getProduct(); 
		   listProduct.remove(product.getProductId()==productId);
          return "Successfully deleted...";
	}
	
	
}
