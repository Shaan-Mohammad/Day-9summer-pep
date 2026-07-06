package com.shaan.carlos;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Login Successful!";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "Welcome to Carlos Dashboard";
    }
}