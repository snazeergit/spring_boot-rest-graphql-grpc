package com.example.employees.grpc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.example.employees")
@EntityScan("com.example.employees.common")
@EnableJpaRepositories("com.example.employees.common")
public class EmployeeGrpcApplication {
    public static void main(String[] args) { SpringApplication.run(EmployeeGrpcApplication.class, args); }
}
