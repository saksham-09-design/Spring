package org.example.springmvc.controller;


import org.example.springmvc.model.Student;
import org.example.springmvc.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
public class StudentController {
    @Autowired
    StudentService service;

    @RequestMapping("/")
    public String studentLogin(Model m){
        m.addAttribute("student", new Student());
        return "login";
    }

    @RequestMapping("/login")
    public String loginSuccess(@ModelAttribute("student") Student s, Model m){
        service.save(s);
        System.out.println(s);
        m.addAttribute("students",service.getAllStudents());
        return "success";
    }
}
