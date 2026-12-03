package com.example.EmployeeManagement.Service;

import com.example.EmployeeManagement.Entity.Employee;
import com.example.EmployeeManagement.Repository.EmployeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeRepository employeRepository;

    public List<Employee> addAllEmp(List<Employee> employees) {
        return employeRepository.saveAll(employees);
    }

    public List<Employee> getAllEmp() {
        return employeRepository.findAll();
    }

    public Employee getEmpById(int id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Employee not found with ID: " + id
                ));
    }

    public Employee updateEmployee(Integer id, Employee employee) {

        Employee existingEmployee = getEmpById(id);

        existingEmployee.setEmployeeName(employee.getEmployeeName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setPhoneNumber(employee.getPhoneNumber());
        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setSalary(employee.getSalary());
        existingEmployee.setJoiningDate(employee.getJoiningDate());

        return employeRepository.save(existingEmployee);
    }

    public String deleteById(int id) {
        Employee emp = getEmpById(id);
        employeRepository.delete(emp);
        return "Employee deleted successfull";
    }
}
