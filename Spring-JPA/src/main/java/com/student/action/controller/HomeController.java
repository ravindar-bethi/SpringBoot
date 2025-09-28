package com.student.action.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HomeController {

    @GetMapping("/admin")
    public String admin() {
        return "Welcome ,admin";
    }

    @GetMapping("/user")
    public String user() {
        return "Welcome ,user";
    }

    @GetMapping("/home")
    public String home() {
        return "Welcome ,home";
    }
}
