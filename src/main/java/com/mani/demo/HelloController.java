package com.mani.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/")
    public String hello() {
        return "Hello, World!";
    }
     @GetMapping("/about")
    public String about() {
        return "My First Spring Boot API";
    }
}
