package com.example.app.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.app.entity.Employee;
import com.example.app.repository.EmployeeRepository;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Create Employee (requires valid token)
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
//        Employee saved = employeeRepository.save(employee);
        Employee saved = employeeRepository.save(employee);
        
        return ResponseEntity.ok(saved);
    }

    // Fetch all Employees (requires valid token)
    @GetMapping
    public ResponseEntity<?> getAllEmployees() {
        return ResponseEntity.ok(employeeRepository.findAll());
    }
}