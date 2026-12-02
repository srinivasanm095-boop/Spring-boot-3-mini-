package com.example.demo4.DAO;

import org.springframework.stereotype.Component;

import com.example.demo4.Model.StudentEntity;
import com.example.demo4.Repository.StudentRepository;

@Component 
public class StudentDAO {
    private final StudentRepository repository;
    public StudentDAO(StudentRepository repository){
        this.repository=repository;
    }
    //insert a new row into table
    public StudentEntity saveStudent(StudentEntity student){
        return repository.save(student);
    }

    
}
