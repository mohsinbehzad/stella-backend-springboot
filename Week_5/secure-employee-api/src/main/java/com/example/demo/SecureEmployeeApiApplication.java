package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SecureEmployeeApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(SecureEmployeeApiApplication.class, args);
        System.out.println("\n>>> Secure Employee API running on http://localhost:8080");
        System.out.println(">>> Signup: POST /auth/signup | Login: POST /auth/login");
        System.out.println(">>> Employees (needs Bearer token): /api/employees\n");
    }
}
