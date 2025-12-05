package com.franco.apppikthootea.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.franco.apppikthootea.dto.DtoUser;
import com.franco.apppikthootea.entity.User;
import com.franco.apppikthootea.service.UserService;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody DtoUser dto) {
        return userService.register(dto);
    }
    
    @GetMapping("/register") 
    public String showRegisterForm(Model model) {
        model.addAttribute("dtoUser", new DtoUser());
        return "register";
    }
    
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("dtoUser", new DtoUser());
        return "login"; 
    }
    
    @PostMapping("/login")
    public String login(@ModelAttribute DtoUser dto, RedirectAttributes redirect) {
        
        User user = userService.login(dto.getEmail(), dto.getPassword());

        if (user == null) {
            redirect.addFlashAttribute("error", "Credenciales incorrectas");
            return "redirect:/user/login"; 
        }

        redirect.addFlashAttribute("success", "Bienvenido " + user.getName() + ". Ahora te redirigimos al registro.");
        return "redirect:/user/register";
    }
 

}
