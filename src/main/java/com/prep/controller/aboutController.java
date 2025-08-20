package com.prep.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.service.annotation.GetExchange;

@Controller
public class aboutController {
    @GetMapping("about")
    public String about(){
        return "about";
    }
}
