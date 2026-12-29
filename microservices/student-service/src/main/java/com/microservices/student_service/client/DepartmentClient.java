package com.microservices.student_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.microservices.student_service.dto.DepartmentResponse;

@FeignClient(name = "department-service")
public interface DepartmentClient {

    @GetMapping("/api/departments/{id}")
    DepartmentResponse getDepartmentById(@PathVariable("id") Long id);
}