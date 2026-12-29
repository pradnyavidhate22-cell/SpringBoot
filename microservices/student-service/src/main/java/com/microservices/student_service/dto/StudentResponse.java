package com.microservices.student_service.dto;

public class StudentResponse {

    private Long id;
    private String name;
    private String email;
    private Long departmentId;
    private DepartmentResponse department;

    public StudentResponse() {
    }

    public StudentResponse(Long id, String name, String email,
                           Long departmentId, DepartmentResponse department) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.departmentId = departmentId;
        this.department = department;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public DepartmentResponse getDepartment() {
        return department;
    }

    public void setDepartment(DepartmentResponse department) {
        this.department = department;
    }
}