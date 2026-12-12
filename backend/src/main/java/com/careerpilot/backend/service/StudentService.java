package com.careerpilot.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.careerpilot.backend.model.Student;
import com.careerpilot.backend.repository.StudentRepository;
import com.careerpilot.backend.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(Student student) {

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

        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    public List<Student> searchStudentsBySkill(String skill) {
    return studentRepository.findBySkill(skill);
}
    public Page<Student> getStudentsWithPagination(int page, int size) {

    Pageable pageable = PageRequest.of(page, size);

    return studentRepository.findAll(pageable);
}
    public Student getStudentById(Long id) {
    return studentRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException(
            "Student not found with ID: " + id));
}
public Student updateStudent(Long id, Student updatedStudent) {
    Student existingStudent = getStudentById(id);
    if (updatedStudent.getName() == null || updatedStudent.getName().isBlank()) {
    throw new IllegalArgumentException("Student name is required");
}

if (updatedStudent.getCollege() == null || updatedStudent.getCollege().isBlank()) {
    throw new IllegalArgumentException("College name is required");
}

if (updatedStudent.getSkill() == null || updatedStudent.getSkill().isBlank()) {
    throw new IllegalArgumentException("Skill is required");
}

    existingStudent.setName(updatedStudent.getName());
    existingStudent.setCollege(updatedStudent.getCollege());
    existingStudent.setSkill(updatedStudent.getSkill());

    return studentRepository.save(existingStudent);
}
public void deleteStudent(Long id) {
    Student student = getStudentById(id);
    studentRepository.delete(student);
}
public List<Student> getStudentsSortedById() {
    return studentRepository.findAll(
        Sort.by(Sort.Direction.ASC, "id")
    );
}
}