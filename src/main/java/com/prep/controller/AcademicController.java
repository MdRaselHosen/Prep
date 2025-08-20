package com.prep.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AcademicController {
    @GetMapping("academic")
    public String AcademicController(){
        return "academic";
    }
}
