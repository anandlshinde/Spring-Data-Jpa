package com.sbms.service;

import java.util.List;

import com.sbms.dto.CategoryDto;

public interface ICategory {

	void saveCategoryProduct(CategoryDto categoryDto);
	
	List<CategoryDto> getAllCategories();
}
