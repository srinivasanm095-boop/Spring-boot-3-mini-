package com.example.demo4.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo4.Model.StudentEntity;

public interface  StudentRepository extends JpaRepository<StudentEntity, Integer> {
    
}
