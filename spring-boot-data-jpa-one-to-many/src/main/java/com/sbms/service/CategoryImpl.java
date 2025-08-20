package com.sbms.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.sbms.dto.CategoryDto;
import com.sbms.entity.Category;
import com.sbms.mapper.CategoryMapper;
import com.sbms.repository.CategoryRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CategoryImpl implements ICategory{
	
	private final CategoryRepository categoryRepository;
	private final CategoryMapper categoryMapper;

	@Override
	public void saveCategoryProduct(CategoryDto categoryDto) {
		Category category=categoryMapper.toEntity(categoryDto);
		categoryRepository.save(category);
		System.out.print("Category saved successfully!");
	}

	@Override
	public List<CategoryDto> getAllCategories() {
		List<Category> categories=categoryRepository.findAll();
		List<CategoryDto> categoryList=categories.stream().map(category -> categoryMapper.toDto(category))
		.collect(Collectors.toList());
		return categoryList;
	}

}
