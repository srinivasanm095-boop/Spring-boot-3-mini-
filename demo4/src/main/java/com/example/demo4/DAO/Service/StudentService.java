package com.example.demo4.DAO.Service;

import org.springframework.stereotype.Service;

import com.example.demo4.DAO.StudentDAO;
import com.example.demo4.Model.StudentEntity;

@Service
public class StudentService {

    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    public StudentEntity addStudent(StudentEntity student) {
        return dao.saveStudent(student);
    }
}