package com.sbms.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.sbms.dto.StudentDto;
import com.sbms.entity.Student;
import com.sbms.mapper.StudentMapper;
import com.sbms.repository.StudentRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements IStudentService{
	
	private final StudentRepository studentRepository;
	private final StudentMapper studentMapper;

	@Override
	public void saveStudent(StudentDto studentDto) {
		Student student	=studentMapper.toEntity(studentDto);
		studentRepository.save(student);
	}

	@Override
	public List<StudentDto> getAllStudents() {
		List<Student> students=studentRepository.findAll();
		List<StudentDto> studentsList =students.stream().map(student -> studentMapper.toDto(student))
						.collect(Collectors.toList());
		return studentsList;
	}

}
