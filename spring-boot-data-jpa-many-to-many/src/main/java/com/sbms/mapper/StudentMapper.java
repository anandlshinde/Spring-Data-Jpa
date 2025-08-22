package com.sbms.mapper;

import java.util.HashSet;
import java.util.Set;
import com.sbms.repository.StudentRepository;
import org.springframework.stereotype.Component;

import com.sbms.dto.CourseDto;
import com.sbms.dto.StudentDto;
import com.sbms.entity.Course;
import com.sbms.entity.Student;

@Component
public class StudentMapper {

    private final StudentRepository studentRepository;

    StudentMapper(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
	
	public Student toEntity(StudentDto studentDto) {
		Student student=new Student();
		student.setName(studentDto.getName());
		Set<Student> students=new HashSet<>();
		Set<Course> courses=new HashSet<>();
		students.add(student);
		for(CourseDto courseDto:studentDto.getCourses()) {
			Course course=new Course();
			course.setTitle(courseDto.getTitle());
			course.setStudents(students);
			courses.add(course);
		}
		student.setCourses(courses);
		return student;
	}
	
	public StudentDto toDto(Student student) {
		StudentDto studentDto=new StudentDto();
		studentDto.setId(student.getId());
		studentDto.setName(student.getName());
		//Set<StudentDto> studentsDto=new HashSet<>();
		Set<CourseDto> coursesDto=new HashSet<>();
		//studentsDto.add(studentDto);
		for(Course course:student.getCourses()) {
			CourseDto courseDto=new CourseDto();
			courseDto.setId(course.getId());
			courseDto.setTitle(course.getTitle());
			//courseDto.setStudents(studentsDto);
			coursesDto.add(courseDto);
		}
		studentDto.setCourses(coursesDto);
		return studentDto;
	}

}
