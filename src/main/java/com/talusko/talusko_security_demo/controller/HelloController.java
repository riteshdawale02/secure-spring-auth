package com.talusko.talusko_security_demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.talusko.talusko_security_demo.Entity.Student;

import jakarta.servlet.http.HttpServletRequest;


@RestController
public class HelloController {

    private final List<Student> students = new ArrayList<>(List.of(
        new Student(12,"ritesh",67),
        new Student(11,"aditya",77)
    ));

    @GetMapping("/home")
    public String getMethodName() {
        return "Welcome to talusko ";
    }

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return students;
    }

    @PostMapping("/student")
    public Student addStudent(@RequestBody Student student){
        students.add(student);
        return student;
    }
    

    @GetMapping("/csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request) {
        return (CsrfToken)request.getAttribute("_csrf");

    }
    
}
