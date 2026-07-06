package com.shaan.proj6jul.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/")
    public  String home(){
        return "Welcome ";
    }

    @GetMapping("/user")
    public  String userPage(){
        return "Welcome User";
    }
    @GetMapping("/admin")
    public  String admin(){
        return "Welcome admin";
    }


}
