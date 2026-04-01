package com.example.manyTomanyPractices.CategoryManagment.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.manyTomanyPractices.CategoryManagment.CategoryMapper.CategoryMapper;
import com.example.manyTomanyPractices.CategoryManagment.DTO.CategorgResponseDTO;
import com.example.manyTomanyPractices.CategoryManagment.DTO.CategoryRequestDTO;
import com.example.manyTomanyPractices.CategoryManagment.Repository.CategoryRepo;
import com.example.manyTomanyPractices.Model.Categorys;
import com.example.manyTomanyPractices.Model.OrderDetails;
import com.example.manyTomanyPractices.Model.Product;
import com.example.manyTomanyPractices.Model.User;
import com.example.manyTomanyPractices.OrderManagement.Repository.OrderRepo;
import com.example.manyTomanyPractices.ProductManagement.Repository.ProductRepo;
import com.example.manyTomanyPractices.userManagement.Repository.UserRepo;

@Service
public class CategoryService implements CategoryServiceInterface {

	
	@Autowired
	private CategoryRepo repo;
	@Autowired
	private ProductRepo productRepo;
	@Override
	public ResponseEntity<CategorgResponseDTO> addCategory(String request) {
		Categorys cat=new Categorys();
		cat.setCategoryName(request);
		 repo.save(cat);
		 CategorgResponseDTO response= CategoryMapper.categoryResponse(cat);
		
		 return ResponseEntity.status(HttpStatus.CREATED).body(response);
}
	@Override
	public List<CategorgResponseDTO> getCategorys() {
		List<Categorys>list=repo.findAll();
		return list.stream().map(CategoryMapper::categoryResponse).toList();
	}
	@Override
	public String updatedCategoty(int productId, String categoryName) {
		      Product pro=productRepo.findById(productId).orElseThrow(()->new RuntimeException("No record found"));
		            Categorys cat=  pro.getCategory();
		                    cat.setCategoryName(categoryName);
		                    repo.save(cat);
		return "successfully updated...";
	}
	@Override
	public String deleteCategory(int productId, int categoryID) {
		   Product product=  productRepo.findById(productId).orElseThrow(()->new RuntimeException("No record found"));
		         Categorys cat=repo.findById(categoryID).orElseThrow(()-> new RuntimeException("No Record found"));
		        Categorys oldCat= product.getCategory();
		              if(cat.getId()==oldCat.getId())
		              {
		            	  product.setCategory(null);
		            	  cat.setProduct(null);
		            	  repo.delete(cat);
		              }
		              productRepo.save(product);
		return "Successfully Deleted....";
	}
	@Override
	public String delete(int categoryId) {
		Categorys cate=repo.findById(categoryId).get();
		           repo.delete(cate);
		return "Successfully Deleted...";
	}
	@Override
	public String joinCategory(int productId, int cate) {
		Product product=productRepo.findById(productId).get();
		     Categorys cat=repo.findById(cate).get();
		               cat.setCategoryName("Elecetonics");
		     product.setCategory(cat);
		     List<Product> p=new ArrayList<>();
		                  p.add(product);
		                  cat.setProduct(p);
		                  productRepo.save(product);
		return "successfully Joined...";
	}
	
	

}
