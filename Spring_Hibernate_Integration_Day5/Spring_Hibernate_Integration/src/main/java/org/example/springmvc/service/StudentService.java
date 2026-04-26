package org.example.springmvc.service;

import org.example.springmvc.model.Student;

import java.util.List;

public interface StudentService {
    void save(Student s);
    List<Student> getAllStudents();
}
