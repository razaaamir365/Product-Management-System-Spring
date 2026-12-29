package com.aamir.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
    public String greet(){
        return "Welcome to Aamir!!!";
    }
    @RequestMapping("/about")
    public String about(){
        return "We Don't teach, We Educate!!!";
    }
}
