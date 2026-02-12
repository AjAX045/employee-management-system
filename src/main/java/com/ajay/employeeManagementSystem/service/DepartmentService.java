package com.ajay.employeeManagementSystem.service;

import com.ajay.employeeManagementSystem.entity.Department;
import com.ajay.employeeManagementSystem.repository.DepartmentRepository;
import com.ajay.employeeManagementSystem.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository deptRepo;
    private final EmployeeRepository empRepo;

    public DepartmentService(DepartmentRepository deptRepo, EmployeeRepository empRepo) {
        this.deptRepo = deptRepo;
        this.empRepo = empRepo;
    }

    public Department create(Department dept) {
        return deptRepo.save(dept);
    }

    public List<Department> getAll() {
        return deptRepo.findAll();
    }

    public void delete(Long id) {
        if(empRepo.existsByDepartmentId(id)) {
            throw new RuntimeException("Department has employees mapped to it");
        }
        deptRepo.deleteById(id);
    }
}
