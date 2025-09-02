package com.expl.SpringSecrty.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;

@RestController
public class CommonController {

	
	 private List<Students> students = new ArrayList<>(List.of(
		        new Students(1, "Rahul", 85.5),
		        new Students(2, "Riya", 92.0)
		    ));
	 
	@GetMapping("/")
	public String home(HttpServletRequest http) {
		
		return "Welcome To Home! " + http.getSession().getId(); 
	}
	
	 @GetMapping("/students")
	public List<Students> getStudents()
	{
		return students;
	}
	 
	 @GetMapping("/csrf ")
	 public CsrfToken getCsrfToken(HttpServletRequest request) {
		 return (CsrfToken) request.getAttribute("_csrf");
	 }
	 
	 @PostMapping("/add/students")
	 public Students addStudent(@RequestBody Students studentData)
	 {
		 students.add(studentData);
		 return studentData;
	 }
	
}
