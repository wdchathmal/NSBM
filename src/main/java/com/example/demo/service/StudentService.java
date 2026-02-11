package com.example.demo.service;

import com.example.demo.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StudentService {

    Student saveStudent(Student student);

    Page<Student> getAllStudents(Pageable pageable);
}
