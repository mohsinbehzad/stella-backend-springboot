package com.example.employeecrud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeCrudApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmployeeCrudApiApplication.class, args);
        System.out.println("\n>>> Employee CRUD API is running on http://localhost:8080/api/employees\n");
    }
}
