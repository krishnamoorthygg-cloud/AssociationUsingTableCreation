package com.example.manyTomanyPractices.CategoryManagment.CategoryMapper;

import com.example.manyTomanyPractices.CategoryManagment.DTO.CategorgResponseDTO;
import com.example.manyTomanyPractices.CategoryManagment.DTO.CategoryRequestDTO;
import com.example.manyTomanyPractices.Model.Categorys;

public class CategoryMapper {

	public static CategorgResponseDTO categoryResponse(Categorys cat)
	{
		CategorgResponseDTO categorys=new CategorgResponseDTO();
		                    categorys.setCategoryName(cat.getCategoryName());
		                    return categorys;
	}
	
	public static Categorys categoryRequest(CategoryRequestDTO request)
	{
		Categorys category=new Categorys();
		category.setCategoryName(request.getCategoryName());
		return category;
	}
}
