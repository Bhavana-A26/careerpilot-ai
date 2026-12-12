package com.careerpilot.backend.controller;

import java.util.Map;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;

import com.careerpilot.backend.model.Student;
import com.careerpilot.backend.service.StudentService;

@RestController
public class HelloController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/api/hello")
    public String sayHello() {
        return "Welcome to CareerPilot AI!";
    }

    @GetMapping("/api/status")
    public Map<String, String> getStatus() {
        return Map.of(
            "project", "CareerPilot AI",
            "status", "Running",
            "version", "1.0"
        );
    }

    @PostMapping("/api/student")
    public Student createStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    @GetMapping("/api/students")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/api/student/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // Pagination API
    @GetMapping("/api/students/page")
    public Page<Student> getStudentsWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return studentService.getStudentsWithPagination(page, size);
    }

    // Sorting API
    @GetMapping("/api/students/sort")
    public List<Student> getStudentsSortedById() {
        return studentService.getStudentsSortedById();
    }

    // Search API
    @GetMapping("/api/students/search")
    public List<Student> searchStudentsBySkill(
            @RequestParam String skill) {

        return studentService.searchStudentsBySkill(skill);
    }

    @PutMapping("/api/student/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    @DeleteMapping("/api/student/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully!";
    }
}