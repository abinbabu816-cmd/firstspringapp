
package com.example.firstspringapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello! Welcome to Spring Boot REST API.";
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome! My Spring Boot project is working.";
    }
}
