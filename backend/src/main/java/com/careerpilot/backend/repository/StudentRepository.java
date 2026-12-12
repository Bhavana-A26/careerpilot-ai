package com.careerpilot.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.careerpilot.backend.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}