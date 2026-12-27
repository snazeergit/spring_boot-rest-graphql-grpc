package com.example.employees.common;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100)
    private String firstName;
    @Column(nullable = false, length = 100)
    private String lastName;
    @Column(nullable = false, unique = true, length = 255)
    private String email;
    @Column(nullable = false, length = 100)
    private String department;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal salary;

    protected Employee() {
    }

    public Employee(Long id, String firstName, String lastName, String email, String department, BigDecimal salary) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.department = department;
        this.salary = salary;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    void setFirstName(String value) {
        firstName = value;
    }

    void setLastName(String value) {
        lastName = value;
    }

    void setEmail(String value) {
        email = value;
    }

    void setDepartment(String value) {
        department = value;
    }

    void setSalary(BigDecimal value) {
        salary = value;
    }
}
