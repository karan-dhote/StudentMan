package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;
import com.example.demo.service.StudentServiceImpl;

@RestController
public class StudentController {

	@Autowired
	StudentService ss;
	
	@PostMapping("addStudent1") 
	String addStudent(@RequestBody Student s)
	{
		ss.saveStudent(s);
		return "student added";
		
	}
	
	@DeleteMapping("deleteStudent/{id}")
	String deleteStudent(@PathVariable int id)
	{
		
		ss.deleteStudent(id);
	
		return "student deleted";
	}
	
	
}