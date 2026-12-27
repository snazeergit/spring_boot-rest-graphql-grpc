package com.example.employees.common;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Employee> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Employee> findById(long id) {
        return repository.findById(id);
    }

    public Employee create(EmployeeInput input) {
        return repository.save(from(input));
    }

    public Optional<Employee> update(long id, EmployeeInput input) {
        return repository.findById(id).map(employee -> {
            Employee values = from(input);
            employee.setFirstName(values.getFirstName());
            employee.setLastName(values.getLastName());
            employee.setEmail(values.getEmail());
            employee.setDepartment(values.getDepartment());
            employee.setSalary(values.getSalary());
            return repository.save(employee);
        });
    }

    public boolean delete(long id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }

    private Employee from(EmployeeInput input) {
        if (input == null || blank(input.firstName()) || blank(input.lastName()) || blank(input.email()) || blank(input.department()) || input.salary() == null || input.salary().signum() < 0)
            throw new IllegalArgumentException("firstName, lastName, email, department and a non-negative salary are required");
        return new Employee(null, input.firstName().trim(), input.lastName().trim(), input.email().trim(), input.department().trim(), input.salary());
    }

    private boolean blank(String value) {
        return value == null || value.isBlank();
    }
}
