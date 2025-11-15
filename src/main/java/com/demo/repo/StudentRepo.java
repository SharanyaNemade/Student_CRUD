package com.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.models.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {

}
