package com.sbms.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.sbms.dto.CategoryDto;
import com.sbms.dto.ProductDto;
import com.sbms.entity.Category;
import com.sbms.entity.Product;

@Component
public class CategoryMapper {
	
	public Category toEntity(CategoryDto categoryDto) {
		Category category=new Category();
		category.setName(categoryDto.getCategoryName());
		
		List<Product> productList=new ArrayList<>();
		for(ProductDto productDto:categoryDto.getProductDto()) {
			Product product=new Product();
			product.setName(productDto.getName());
			product.setPrice(productDto.getPrice());
			product.setCategory(category);
			productList.add(product);
		}
		category.setProducts(productList);
		return category;
	}
	
	public CategoryDto toDto(Category category) {
		CategoryDto categoryDto=new CategoryDto();
		categoryDto.setCategoryName(category.getName());
		categoryDto.setId(category.getId());
		List<ProductDto> productList=new ArrayList<>();
		for(Product product: category.getProducts()) {
			ProductDto productDto=new ProductDto();
			productDto.setName(product.getName());
			productDto.setPrice(product.getPrice());
			productDto.setId(product.getId());
			productList.add(productDto);
		}
		categoryDto.setProductDto(productList);
		return categoryDto;
	}
	

}
