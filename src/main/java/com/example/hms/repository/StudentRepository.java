package com.example.hms.repository;

import com.example.hms.entity.Student;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    @Procedure(procedureName = "GetAllStudents")
    List<Student> getAllStudents();
}
