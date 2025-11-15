package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.models.Student;
import com.demo.repo.StudentRepo;

@Service
public class StudentService {
	
	@Autowired
	StudentRepo repo;
	
	public List<Student> getStudents() {
		return repo.findAll();
	}
	
	public Student saveStudent(Student student) {
		return repo.save(student);
	}

	public int getSum(int i, int j) {
		return i+j;
	}
	
}
