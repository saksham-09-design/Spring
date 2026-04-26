package org.example.form.connecter;

import org.example.form.model.LoginClass;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ControllerClass {
    @RequestMapping("/")
    public String login(Model m){
        m.addAttribute("user", new LoginClass());
        return "home";
    }
    @RequestMapping("/login")
    public String success(@ModelAttribute("user") LoginClass l){
        return "success";
    }
}
