package com.example.EmployeeManagement.Specification;

import com.example.EmployeeManagement.Entity.Employee;
import org.springframework.data.jpa.domain.Specification;

public class EmployeeSpecification {

    public static Specification<Employee> hasDepartment(String department){
        return ((root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("department") , department));
    }

    public static Specification<Employee> hasName(String name) {

        return (root, query, criteriaBuilder) ->
                criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("employeeName")),
                        "%" + name.toLowerCase() + "%"
                );
    }

    public static Specification<Employee> hasSalary(Double salary){
        return ((root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("salary") , salary));
    }

}
