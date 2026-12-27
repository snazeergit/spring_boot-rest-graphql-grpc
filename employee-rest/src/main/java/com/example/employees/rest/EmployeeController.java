package com.example.employees.rest;

import com.example.employees.common.Employee;
import com.example.employees.common.EmployeeInput;
import com.example.employees.common.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService employees;

    public EmployeeController(EmployeeService employees) {
        this.employees = employees;
    }

    @GetMapping
    public List<Employee> list() {
        return employees.findAll();
    }

    @GetMapping("/{id}")
    public Employee get(@PathVariable("id") long id) {
        return employees.findById(id).orElseThrow(() -> missing(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee create(@RequestBody EmployeeInput input) {
        return write(() -> employees.create(input));
    }

    @PutMapping("/{id}")
    public Employee update(@PathVariable("id") long id, @RequestBody EmployeeInput input) {
        return write(() -> employees.update(id, input).orElseThrow(() -> missing(id)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") long id) {
        if (!employees.delete(id)) throw missing(id);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> invalid(IllegalArgumentException exception) {
        return Map.of("error", exception.getMessage());
    }

    private Employee write(java.util.function.Supplier<Employee> operation) {
        return operation.get();
    }

    private ResponseStatusException missing(long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee " + id + " not found");
    }
}
