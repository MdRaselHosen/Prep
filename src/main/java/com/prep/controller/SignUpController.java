package com.prep.controller;

import com.prep.dto.LoginDto;
import com.prep.dto.RegistrationDto;
import com.prep.model.User;
import com.prep.model.UserType;
import com.prep.services.UserService;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SignUpController {

   private final UserService userService;

    public SignUpController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("signin")
    public String SignUpPage(Model model){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated() &&
        !(authentication instanceof AnonymousAuthenticationToken)){
            return "redirect:/dashboard";
        }else{
            model.addAttribute("dto", new RegistrationDto());
            return "signup";

        }


    }

    @PostMapping("signin")
    public String SignIn(@ModelAttribute RegistrationDto dto, Model model){

        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setUserType(UserType.STUDENT);
        user.setRole("STUDENT");

        userService.save(user);
        LoginDto loginDto = new LoginDto();
        loginDto.setRegistrationSuccess(true);

        model.addAttribute("dto", loginDto);

        return "login";
    }
}
