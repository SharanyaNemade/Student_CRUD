package com.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.demo.models.Student;
import com.demo.repo.StudentRepo;
import com.demo.service.StudentService;

@SpringBootTest
class DemoApplicationTests {

	@InjectMocks
	StudentService service;
	
	@Mock
	StudentRepo repo;
	
	
	@Test
	void testSum() {
		assertEquals(7, service.getSum(2,5));
	}
	
	
	@Test
	void testGetStudents() {
		Student s1 = new Student(1, "Shyam", 27, "d@gmail.com");
		Student s2 = new Student(2, "Yam", 28, "f@gmail.com");
		
		
		List<Student> students = new ArrayList<Student>();
		students.add(s2);	
		students.add(s1);
		
		
		//	MOCK
		
		when(repo.findAll()).thenReturn(students);
		
		assertEquals(service.getStudents(), students);
	}

}

