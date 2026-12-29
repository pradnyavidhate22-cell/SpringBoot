package com.microservices.department_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.microservices.department_service.entity.Department;
import com.microservices.department_service.repository.DepartmentRepository;

@Service
public class DepartmentService {

    private final DepartmentRepository repository;

    public DepartmentService(DepartmentRepository repository) {
        this.repository = repository;
    }

    public Department createDepartment(Department department) {
        return repository.save(department);
    }

    public List<Department> getAllDepartments() {
        return repository.findAll();
    }

    public Department getDepartmentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
    }

    public Department updateDepartment(Long id, Department updatedDepartment) {
        Department department = getDepartmentById(id);

        department.setDepartmentName(updatedDepartment.getDepartmentName());
        department.setDepartmentCode(updatedDepartment.getDepartmentCode());
        department.setLocation(updatedDepartment.getLocation());

        return repository.save(department);
    }

    public void deleteDepartment(Long id) {
        Department department = getDepartmentById(id);
        repository.delete(department);
    }
}