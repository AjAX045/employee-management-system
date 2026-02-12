package com.ajay.employeeManagementSystem.controller;

import com.ajay.employeeManagementSystem.dto.EmployeeResponseDTO;
import com.ajay.employeeManagementSystem.entity.Employee;
import com.ajay.employeeManagementSystem.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }
    
    //Create a new employee.
    // Manager is optional. Department must exist.
    @PostMapping
    public ResponseEntity<Employee> create(@RequestBody Employee emp){
        return ResponseEntity.status(201).body(service.create(emp));
    }
    
    // Fetch all employees along with department name and manager name.
    // Uses JOIN query internally.
    @GetMapping
    public List<EmployeeResponseDTO> getAll(){
        return service.getAll();
    }
    
    // Fetch single employee by ID.
    @GetMapping("/{id}")
    public Employee get(@PathVariable Long id){
        return service.get(id);
    }
    
    // Update employee details including department or manager change.
    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody Employee emp){
        return service.update(id, emp);
    }

    // Delete an employee.
    // If employee is a manager, subordinates' manager_id becomes NULL.
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.ok("Employee deleted");
    }
}
