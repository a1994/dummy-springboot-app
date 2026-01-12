package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;
import java.util.List;

@RestController
public class HelloController {
    
    private static final List<String> CONTINENTS = Arrays.asList(
        "Asia", "Africa", "North America", "South America", "Antarctica", "Europe", "Australia"
    );
    
    @GetMapping("/")
    public String hello() {
        return "Hello from Spring Boot!";
    }
    
    @GetMapping("/health")
    public String health() {
        return "OK";
    }
    
    @GetMapping("/getContinents")
    public List<String> getContinents() {
        return CONTINENTS;
    }
}
