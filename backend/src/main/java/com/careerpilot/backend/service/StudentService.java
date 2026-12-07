package com.careerpilot.backend.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.careerpilot.backend.model.Student;

@Service
public class StudentService {

    private List<Student> students = new ArrayList<>();

    public Student addStudent(Student student)
    {

    if (student == null) {
        throw new IllegalArgumentException("Student details cannot be empty");
    }

    if (student.getName() == null || student.getName().isBlank()) {
        throw new IllegalArgumentException("Student name is required");
    }

    if (student.getCollege() == null || student.getCollege().isBlank()) {
        throw new IllegalArgumentException("College name is required");
    }

    if (student.getSkill() == null || student.getSkill().isBlank()) {
        throw new IllegalArgumentException("Skill is required");
    }

    students.add(student);
    return student;
    }

    public List<Student> getAllStudents() 
    {
    return students;
    }
}