package com.example.employees.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.example.employees")
@EntityScan("com.example.employees.common")
@EnableJpaRepositories("com.example.employees.common")
public class EmployeeRestApplication {
    public static void main(String[] args) { SpringApplication.run(EmployeeRestApplication.class, args); }
}

