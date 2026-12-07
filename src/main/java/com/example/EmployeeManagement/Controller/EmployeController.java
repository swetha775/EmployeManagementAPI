package com.example.EmployeeManagement.Controller;

import com.example.EmployeeManagement.Entity.Employee;
import com.example.EmployeeManagement.Service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Employee Management",
        description = "APIs for managing employee records"
)
@RestController
@RequestMapping("/emp")
public class EmployeController {

    @Autowired
    EmployeeService employeService;

    @PostMapping("/saveAll")
    public List<Employee> addEmp(@RequestBody List<Employee> employees){
        return employeService.addAllEmp(employees);
    }

    @Operation(
            summary = "Get all employees",
            description = "Retrieves all employee records from the database"
    )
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

    // Search by employee name
    @GetMapping("/search/name")
    public List<Employee> findByName(@RequestParam String name){
        return employeService.findByName(name);
    }

    // Search by email
    @GetMapping("/search/email")
    public List<Employee> searchByEmail(@RequestParam String email) {
        return employeService.searchByEmail(email);
    }

    // Filter by department
    @GetMapping("/filter/department")
    public List<Employee> filterByDepartment(@RequestParam String department) {
        return employeService.filterByDepartment(department);
    }

    //sort
    @GetMapping("/employees/sort")
    public List<Employee> sortOrder(@RequestParam String name ,
                                    @RequestParam(defaultValue = "asc") String direction){
        return employeService.sortByEmployee(name , direction);
    }
    //Pagination
    @GetMapping("/pagination")
    public Page<Employee> getEmployees(@RequestParam(defaultValue = "0") int page ,
                                       @RequestParam(defaultValue = "5") int size ,
                                       @RequestParam(defaultValue = "employeeName") String name ,
                                       @RequestParam(defaultValue = "asc") String direction){
        return employeService.getEmployees(page, size, name,direction);
    }

    //Dynamic Search Employee
    @GetMapping("/search")
    public List<Employee> DynamicSearchEmployee(@RequestParam(required = false) String name,
                                                @RequestParam(required = false) String department ,
                                                @RequestParam(required = false) Double salary){
        return employeService.DynamicSearchEmployee(name ,department ,salary);
    }

}
