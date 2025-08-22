package com.sbms;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.sbms.dto.CourseDto;
import com.sbms.dto.StudentDto;
import com.sbms.service.IStudentService;

@SpringBootApplication
public class SpringBootDataJpaManyToManyApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootDataJpaManyToManyApplication.class, args);
	}
	
	@Autowired
	private IStudentService iStudentService;

	@Override
	public void run(String... args) throws Exception {
		
		StudentDto studentDto=new StudentDto();
		studentDto.setName("Siddhesh Shinde");
		Set<StudentDto> studentDtos=new HashSet<>();
		studentDtos.add(studentDto);
		CourseDto courseDto_one=new CourseDto();
		courseDto_one.setTitle("CORE JAVA");
		
		CourseDto courseDto_two=new CourseDto();
		courseDto_two.setTitle("Spring Boot");
		
		//courseDto_one.setStudents(studentDtos);
		Set<CourseDto> courseDtos=new HashSet<>();
		courseDtos.add(courseDto_one);
		courseDtos.add(courseDto_two);
		
		studentDto.setCourses(courseDtos);
		
		iStudentService.saveStudent(studentDto);
		
		List<StudentDto> studentList =iStudentService.getAllStudents();
		
		studentList.forEach(student -> {
			System.out.println(student);
		});
		
	}

}
