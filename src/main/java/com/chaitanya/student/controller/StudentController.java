package com.chaitanya.student.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

	@GetMapping("/")
	public String home() {

	    return "Welcome to Student Management CI/CD Project - Version 2";
	}

    @GetMapping("/students")
    public String getStudents() {

        return "Student List: Chaitanya, Rahul, Amit";
    }

    @GetMapping("/health")
    public String health() {
        return "Student Management Application is Healthy - Version 2";
    }
    
    @GetMapping("/students/count")
    public String getStudentCount() {

        return "Total Students: 3";
    }
}