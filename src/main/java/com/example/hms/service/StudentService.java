package com.example.hms.service;

import com.example.hms.entity.Student;
import com.example.hms.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository repo;
    public List<Student> all() { return repo.getAllStudents(); }
    public Student get(Long id){ return repo.findById(id).orElseThrow(); }
    public Student save(Student s){ return repo.save(s); }
    public void delete(Long id){ repo.deleteById(id); }
}