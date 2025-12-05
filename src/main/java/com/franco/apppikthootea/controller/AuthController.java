package com.franco.apppikthootea.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping({"/", ""})
public class AuthController {

    @GetMapping("/pikthootea") 
    public String showPikthooteaDashboard(Model model) {
        model.addAttribute("contentPage", "layout/pikthootea :: content");
        return "dashboard"; 
    }
}