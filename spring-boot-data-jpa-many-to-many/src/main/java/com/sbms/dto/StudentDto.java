package com.sbms.dto;

import java.util.Set;

import lombok.Data;

@Data
public class StudentDto {

	private Long id;
	private String name;
	private Set<CourseDto> courses;
}
