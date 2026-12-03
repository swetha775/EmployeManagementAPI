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

    @GetMapping("/getAll")
    public List<Employee> getAll(){
        return employeService.getAllEmp();
    }

    @GetMapping("/get/{id}")
    public Employee getById(@PathVariable int id){
        return employeService.getEmpById(id);
    }

    @PutMapping("/update/{id}")
    public Employee updateEmp(@PathVariable int id ,@RequestBody Employee employee){
        return employeService.updateEmployee(id ,employee);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteById(@PathVariable int id){
        return employeService.deleteById(id);
    }
}
