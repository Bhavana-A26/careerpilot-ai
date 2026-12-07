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
        students.add(student);
        return student ;
    }
    public List<Student> getAllStudents() {
    return students;
}
}