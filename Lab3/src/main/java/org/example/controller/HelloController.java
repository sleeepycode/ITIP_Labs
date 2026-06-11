package org.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello() { return "Hello from Spring Boot"; }
    @GetMapping("/goodbye")
    public String goodbye() { return "Goodbye"; }
    @GetMapping("/greet")
    public String greet(@RequestParam(defaultValue = "Гость") String name) { return "Привет, " + name + "!"; }
    @GetMapping("/user-info")
    public String userInfo(@RequestParam String name, @RequestParam int age) { return "Пользователь: " + name + ", возраст: " + age; }
}
