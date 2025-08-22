package com.sbms.service;

import java.util.List;

import com.sbms.dto.StudentDto;

public interface IStudentService {

	void saveStudent(StudentDto studentDto);
	
	List<StudentDto> getAllStudents();
}
