package com.ajay.employeeManagementSystem.dto;

public class EmployeeResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String department;
    private String manager;

    public EmployeeResponseDTO(Long id, String name, String email, String department, String manager) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.manager = manager;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    public String getManager() { return manager; }
}
