package com.ajay.employeeManagementSystem.repository;

import com.ajay.employeeManagementSystem.dto.EmployeeResponseDTO;
import com.ajay.employeeManagementSystem.entity.Employee;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("""
        SELECT new com.ajay.employeeManagementSystem.dto.EmployeeResponseDTO(
            e.id,
            CONCAT(e.firstName,' ',e.lastName),
            e.email,
            d.name,
            CONCAT(m.firstName,' ',m.lastName)
        )
        FROM Employee e
        LEFT JOIN e.department d
        LEFT JOIN e.manager m
    """)
    List<EmployeeResponseDTO> fetchEmployeeDetails();

    boolean existsByDepartmentId(Long departmentId);

    @Modifying
    @Query("UPDATE Employee e SET e.manager = NULL WHERE e.manager.id = :managerId")
    void removeManagerReference(@Param("managerId") Long managerId);
}
