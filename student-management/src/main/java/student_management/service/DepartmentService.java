
package student_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import student_management.entity.Department;
import student_management.repository.DepartmentRepository;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    // Add Department
    public Department addDepartment(Department department) {
        return departmentRepository.save(department);
    }

    // Get All Departments
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    // Get Department By ID
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Department not found with ID: " + id));
    }

    // Update Department
    public Department updateDepartment(Long id, Department department) {

        Department existingDepartment = getDepartmentById(id);

        existingDepartment.setDepartmentName(department.getDepartmentName());
        existingDepartment.setDepartmentCode(department.getDepartmentCode());

        return departmentRepository.save(existingDepartment);
    }

    // Delete Department
    public String deleteDepartment(Long id) {

        Department department = getDepartmentById(id);

        departmentRepository.delete(department);

        return "Department deleted successfully";
    }
}
