package com.prep.controller;

//import com.prep.model.TeacherAdmin;
import com.prep.dto.AdminDto;
import com.prep.dto.RegistrationDto;
import com.prep.model.User;
import com.prep.model.UserType;
//import com.prep.services.TeacherAdminService;
import com.prep.services.UserService;
import org.springframework.beans.InvalidPropertyException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.management.relation.Role;

@Controller
public class adminController {

    @Autowired
    //TeacherAdminService teacherAdminService;
    UserService userService;
    @GetMapping("admin")
    public String adminPage(){
        return "admin";
    }

    @GetMapping("admin/addAdmin")
    public String addAdmin(Model model) {
        model.addAttribute("dto", new AdminDto());
        return "adminAdd";
    }

    @PostMapping("admin/adminAdd")
    public String saveAdmin(@ModelAttribute AdminDto dto, Model model) throws Exception {

        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        String role = dto.getRole().toUpperCase();
        user.setPassword(dto.getPassword());
        if (role.equals("TEACHER")){
            user.setRole(role);
            user.setUserType(UserType.TEACHER);
        }else if (role.equals("ADMIN")){
            user.setRole(role);
        }else if(role.equals("STUDENT")){
            user.setRole("STUDENT");
        }else{
            throw new Exception("Invalid Role");
        }

        //teacherAdminService.save(teacherAdmin);
        userService.save(user);



        return "redirect:/admin";
    }
}
