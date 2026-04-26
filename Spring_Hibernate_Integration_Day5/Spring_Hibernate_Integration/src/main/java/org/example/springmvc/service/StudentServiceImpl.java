package org.example.springmvc.service;

import org.example.springmvc.DAO.StudentDAO;
import org.example.springmvc.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    StudentDAO dao;

    public void save(Student s){
        dao.save(s);
    }

    public List<Student> getAllStudents(){
        return dao.getAllStudents();
    }
}
