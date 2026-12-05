package com.example.EmployeeManagement.Service;

import com.example.EmployeeManagement.Entity.Employee;
import com.example.EmployeeManagement.Exception.EmployeeNotFoundException;
import com.example.EmployeeManagement.Repository.EmployeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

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
                .orElseThrow(() -> new EmployeeNotFoundException("Employee ID is not found"));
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

    public List<Employee> findByName(String name) {
        return employeRepository.findByEmployeeNameContainingIgnoreCase(name);
    }

    public List<Employee> searchByEmail(String email) {
        return employeRepository.findByEmailIgnoreCase(email);
    }

    public List<Employee> filterByDepartment(String department) {
        return employeRepository.findByDepartmentIgnoreCase(department);
    }

    public List<Employee> sortByEmployee(String name, String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ?Sort.by(name).descending():Sort.by(name).ascending();
        return employeRepository.findAll(sort);
    }
}
