package com.microservices.student_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.microservices.student_service.client.DepartmentClient;
import com.microservices.student_service.dto.DepartmentResponse;
import com.microservices.student_service.dto.StudentResponse;
import com.microservices.student_service.entity.Student;
import com.microservices.student_service.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final DepartmentClient departmentClient;

    public StudentService(StudentRepository studentRepository,
                          DepartmentClient departmentClient) {
        this.studentRepository = studentRepository;
        this.departmentClient = departmentClient;
    }

    public StudentResponse createStudent(Student student) {
        DepartmentResponse department =
                departmentClient.getDepartmentById(student.getDepartmentId());

        Student savedStudent = studentRepository.save(student);

        return convertToResponse(savedStudent, department);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public StudentResponse getStudentById(Long id) {
        Student student = findStudent(id);

        DepartmentResponse department =
                departmentClient.getDepartmentById(student.getDepartmentId());

        return convertToResponse(student, department);
    }

    public StudentResponse updateStudent(Long id, Student updatedStudent) {
        Student student = findStudent(id);

        DepartmentResponse department =
                departmentClient.getDepartmentById(updatedStudent.getDepartmentId());

        student.setName(updatedStudent.getName());
        student.setEmail(updatedStudent.getEmail());
        student.setDepartmentId(updatedStudent.getDepartmentId());

        Student savedStudent = studentRepository.save(student);

        return convertToResponse(savedStudent, department);
    }

    public void deleteStudent(Long id) {
        Student student = findStudent(id);
        studentRepository.delete(student);
    }

    private Student findStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found with id: " + id));
    }

    private StudentResponse convertToResponse(
            Student student, DepartmentResponse department) {

        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getDepartmentId(),
                department
        );
    }
}