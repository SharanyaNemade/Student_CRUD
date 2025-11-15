package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.models.Student;
import com.demo.service.StudentService;

@RestController
//@Controller
//@ResponseBody
@RequestMapping("/student")
public class StudentController {

	@Autowired
	StudentService service;

	@GetMapping("")
	public List<Student> getStudents() {
		return service.getStudents();
	}

	@PostMapping("")
	public Student saveStudent(@RequestBody Student student) {
		return service.saveStudent(student);
	}

}
