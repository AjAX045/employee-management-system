package com.ajay.employeeManagementSystem.controller;

import com.ajay.employeeManagementSystem.entity.Department;
import com.ajay.employeeManagementSystem.service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    // Create a new department.
    // Department name must be unique.
    @PostMapping
    public Department create(@RequestBody Department dept){
        return service.create(dept);
    }

    // Fetch all departments
    @GetMapping
    public List<Department> getAll(){
        return service.getAll();
    }

    //Delete department.
    // Not allowed if employees are mapped to this department.
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.ok("Department deleted");
    }
}
