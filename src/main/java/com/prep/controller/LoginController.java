package com.prep.controller;

import com.prep.dto.LoginDto;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginController {
    @GetMapping("login")
    public String LoginPage(Model model) {

        model.addAttribute("dto", new LoginDto());
        
        return "login";
    }

    @PostMapping("login")
    public String Login(@ModelAttribute LoginDto dto, Model model){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated() &&
        !(authentication instanceof AnonymousAuthenticationToken)){
            return "redirect:/index";
        }else{

            model.addAttribute("dto", new LoginDto());

            return "redirect:login";

        }



    }
}
