package com.sbms;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sbms.dto.CategoryDto;
import com.sbms.dto.ProductDto;
import com.sbms.service.ICategory;

@SpringBootApplication
public class SpringBootDataJpaOneToManyApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(SpringBootDataJpaOneToManyApplication.class, args);
	}
	
	@Autowired
	private ICategory iCategory;

	@Override
	public void run(String... args) throws Exception {
		
		CategoryDto categoryDto=new CategoryDto();
		categoryDto.setCategoryName("Electronics");
		ProductDto productDto_1=new ProductDto();
		productDto_1.setName("Laptop");
		productDto_1.setPrice(80000.00);
		
		ProductDto productDto_2=new ProductDto();
		productDto_2.setName("Mobile");
		productDto_2.setPrice(20000.00);
		
		List<ProductDto> productDtos=new ArrayList<>();
		productDtos.add(productDto_1);
		productDtos.add(productDto_2);
		
		categoryDto.setProductDto(productDtos);
		iCategory.saveCategoryProduct(categoryDto);
		
		List<CategoryDto> categoryDtos =iCategory.getAllCategories();
		categoryDtos.forEach(category -> {
			System.out.print(category);
		});
		
	}

}
