package com.example.employees.common;

import java.math.BigDecimal;

public record EmployeeInput(String firstName, String lastName, String email, String department, BigDecimal salary) {
}
