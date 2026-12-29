package com.microservices.student_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.microservices.student_service.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}