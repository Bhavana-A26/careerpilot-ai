package com.careerpilot.backend.controller;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public String sayHello() {
        return "Welcome to CareerPilot AI!";
    }
    @GetMapping("/api/status")
public Map<String, String> getStatus() {

    return Map.of(
        "project", "CareerPilot AI",
        "status", "Running",
        "version", "1.0",
        "message", "Your career journey starts here!"
    );
}
}