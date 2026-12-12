package com.careerpilot.backend.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.careerpilot.backend.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findBySkill(String skill);

}