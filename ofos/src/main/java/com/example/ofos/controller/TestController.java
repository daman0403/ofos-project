package com.example.ofos.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/test")
public class TestController {

    @GetMapping("/secure")
    public String secureEndpoint() {
        return "Access Granted! JWT is valid.";
    }
}