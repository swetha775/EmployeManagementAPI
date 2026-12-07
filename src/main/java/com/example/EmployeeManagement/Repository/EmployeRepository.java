package com.example.EmployeeManagement.Repository;

import com.example.EmployeeManagement.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeRepository extends JpaRepository<Employee , Integer> , JpaSpecificationExecutor<Employee> {

    // Search by employee name
    List<Employee> findByEmployeeNameContainingIgnoreCase(String employeeName);

    // Search by email
    List<Employee> findByEmailIgnoreCase(String email);

    // Filter by department
    List<Employee> findByDepartmentIgnoreCase(String department);
}
