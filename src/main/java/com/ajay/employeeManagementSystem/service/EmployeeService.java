package com.ajay.employeeManagementSystem.service;

import com.ajay.employeeManagementSystem.dto.EmployeeResponseDTO;
import com.ajay.employeeManagementSystem.entity.Employee;
import com.ajay.employeeManagementSystem.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class EmployeeService {

    private final EmployeeRepository empRepo;

    public EmployeeService(EmployeeRepository empRepo) {
        this.empRepo = empRepo;
    }

    public Employee create(Employee emp) {
        return empRepo.save(emp);
    }

    public List<EmployeeResponseDTO> getAll() {
        return empRepo.fetchEmployeeDetails();
    }

    public Employee get(Long id) {
        return empRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    public Employee update(Long id, Employee updated) {
        Employee emp = get(id);

        emp.setFirstName(updated.getFirstName());
        emp.setLastName(updated.getLastName());
        emp.setEmail(updated.getEmail());
        emp.setDepartment(updated.getDepartment());
        emp.setManager(updated.getManager());

        return empRepo.save(emp);
    }

    public void delete(Long id) {
        empRepo.removeManagerReference(id);
        empRepo.deleteById(id);
    }
}
