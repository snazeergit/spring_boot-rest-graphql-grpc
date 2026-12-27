package com.example.employees.graphql;

import com.example.employees.common.Employee;
import com.example.employees.common.EmployeeInput;
import com.example.employees.common.EmployeeService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class EmployeeGraphqlController {
    private final EmployeeService employees;
    public EmployeeGraphqlController(EmployeeService employees) { this.employees = employees; }
    @QueryMapping public List<Employee> employees() { return employees.findAll(); }
    @QueryMapping public Employee employee(@Argument long id) { return employees.findById(id).orElse(null); }
    @MutationMapping public Employee createEmployee(@Argument EmployeeInput input) { return employees.create(input); }
    @MutationMapping public Employee updateEmployee(@Argument long id, @Argument EmployeeInput input) { return employees.update(id, input).orElse(null); }
    @MutationMapping public Boolean deleteEmployee(@Argument long id) { return employees.delete(id); }
}
