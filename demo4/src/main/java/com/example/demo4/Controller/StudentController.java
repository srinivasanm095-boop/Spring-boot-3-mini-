package com.example.demo4.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo4.DAO.Service.StudentService;
import com.example.demo4.Model.StudentEntity;

@RestController
public class StudentController {
    public final StudentService service;
    public StudentController(StudentService service){
        this.service=service;
    }
    @GetMapping
    public String name() {
        return "Hello world";
    }

    @PostMapping
    public StudentEntity addStudent(@RequestBody StudentEntity student) {
        return service.addStudent(student);
    }
}