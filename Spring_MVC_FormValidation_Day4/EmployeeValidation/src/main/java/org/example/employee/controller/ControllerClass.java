package org.example.employee.controller;

import org.example.employee.model.LoginClass;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.validation.Valid;

@Controller
public class ControllerClass {
    @RequestMapping("/")
    public String login(Model m){
        m.addAttribute("user", new LoginClass());
        return "login";
    }

    @RequestMapping("/login")
    public String success(@Valid @ModelAttribute("user") LoginClass l, BindingResult result){
        if(result.hasErrors())
            return "login";
        return "success";
    }
}
