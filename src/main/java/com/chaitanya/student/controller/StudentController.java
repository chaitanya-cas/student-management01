package com.chaitanya.student.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/")
    public String home() {

        return "Student Management Application Started Successfully!";
    }

    @GetMapping("/students")
    public String getStudents() {

        return "Student List: Chaitanya, Rahul, Amit";
    }

    @GetMapping("/health")
    public String health() {

        return "Application is Running Successfully!";
    }
}