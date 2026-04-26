package org.example.springmvc.DAO;

import org.example.springmvc.model.Student;

import java.util.List;

public interface StudentDAO {
    void save(Student s);
    List<Student> getAllStudents();
}
