package com.backend.practice.controller;
import java.util.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")
public class AppController {

    private final RestTemplate restTemplate = new RestTemplate();

    // 1️⃣ Home route
    @GetMapping("/")
    public String home() {
        return "Spring Boot Docker Demo - Active and Running at 1999 ";
    }

    // 2️⃣ Basic info route
    @GetMapping("/info")
    public String info() {
        return "Hey there";
    }

    // 3️⃣ External API example (fetch random posts)
    @GetMapping("/posts")
    public List<Object> getPosts() {
        Object[] posts = restTemplate.getForObject("https://jsonplaceholder.typicode.com/posts", Object[].class);
        return Arrays.asList(posts).subList(0, 5); // Return only first 5 for simplicity
    }

    // 4️⃣ Path variable example
    @GetMapping("/greet/{name}")
    public String greet(@PathVariable String name) {
        return "Hello, " + name + "! Welcome to the Dockerized Spring Boot Application.";
    }
}