package com.example.shi.controller;

import com.example.shi.model.Customer;
import com.example.shi.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import javax.validation.Valid;

@Controller
public class CustomerController {
    @Autowired
    CustomerService service;

    @RequestMapping("/")
    public String customerLogin(Model m){
        m.addAttribute("customer", new Customer());
        return "login";
    }

    @RequestMapping("/login")
    public String loginSuccess(@Valid @ModelAttribute("customer") Customer c, BindingResult result, Model m){
        if(result.hasErrors())
            return "login";
        service.save(c);
        m.addAttribute("customers",service.getAllCustomers());
        return "success";
    }
}
