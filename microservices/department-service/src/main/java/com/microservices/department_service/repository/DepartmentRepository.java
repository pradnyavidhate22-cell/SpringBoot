package com.microservices.department_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.microservices.department_service.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}