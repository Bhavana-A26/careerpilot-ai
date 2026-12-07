package com.careerpilot.backend.controller;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.careerpilot.backend.model.Student;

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
@PostMapping("/api/student")
//public Map<String, String> createStudent(@RequestBody Map<String, String> student)
public Map<String, String> createStudent(@RequestBody Student student){
    return Map.of(
        "message", "Student details received successfully!",
        "name", student.getName(),
        "college", student.getCollege(),
        "skill", student.getSkill()
    );
}
}