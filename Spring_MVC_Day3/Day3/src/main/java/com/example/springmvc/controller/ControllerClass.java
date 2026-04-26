package com.example.springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class ControllerClass {
	
	@RequestMapping("/")
	public String abc() {
		return "home";
	}
	
	@RequestMapping("/about")
	public ModelAndView about() {
		ModelAndView mvc = new ModelAndView();
		mvc.addObject("about","This is my About Page");
		mvc.setViewName("about");
		return mvc;
	}
	
	@RequestMapping("/welcome")
	public ModelAndView welcome() {
		ModelAndView mvc = new ModelAndView();
		mvc.addObject("welcome","Welcome to our website.");
		mvc.setViewName("welcome");
		return mvc;
	}
	
	@RequestMapping("/contact")
	public String contact(Model m) {
		m.addAttribute("contact","This is my contact Page");
		return "contact";
	}

}
