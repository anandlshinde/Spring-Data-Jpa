package com.sbms.dto;

import java.util.List;

import lombok.Data;

@Data
public class CategoryDto {
	private Long id;
	private String categoryName;
	private List<ProductDto> productDto;
}
