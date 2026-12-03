package com.example.EmployeeManagement.Controller;

import com.example.EmployeeManagement.Entity.Employee;
import com.example.EmployeeManagement.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emp")
public class EmployeController {

    @Autowired
    EmployeeService employeService;

    @PostMapping("/saveAll")
    public List<Employee> addEmp(@RequestBody List<Employee> employees){
        return employeService.addAllEmp(employees);
    }
}
