package com.careerpilot.backend.controller;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.careerpilot.backend.model.Student;
import com.careerpilot.backend.service.StudentService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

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
@GetMapping("/api/students")
public List<Student> getAllStudents() {
    return studentService.getAllStudents();
}
@Autowired
private StudentService studentService;
}