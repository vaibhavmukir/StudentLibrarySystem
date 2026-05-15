package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService {

	   @Autowired
	    private StudentRepository repository;

	    // Save Student
	    public Student saveStudent(Student student) {
	        return repository.save(student);
	    }

	    // Get All Students
	    public List<Student> getAllStudents() {
	        return repository.findAll();
	    }

	    // Get Student By Id
	    public Student getStudentById(Long id) {

	        return repository.findById(id)
	                .orElseThrow(() ->
	                        new RuntimeException("Student Not Found"));
	    }

	    // Update Student
	    public Student updateStudent(Long id, Student student) {

	        Student oldStudent = repository.findById(id)
	                .orElseThrow(() ->
	                        new RuntimeException("Student Not Found"));

	        oldStudent.setName(student.getName());
	        oldStudent.setEmail(student.getEmail());

	        return repository.save(oldStudent);
	    }

	    // Delete Student
	    public String deleteStudent(Long id) {

	        repository.deleteById(id);

	        return "Student Deleted Successfully";
	    }
	}

