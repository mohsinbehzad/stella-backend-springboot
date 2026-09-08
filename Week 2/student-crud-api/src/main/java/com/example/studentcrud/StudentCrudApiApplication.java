package com.example.studentcrud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of the Spring Boot application.
 * @SpringBootApplication combines:
 *   - @Configuration            -> this class can define beans
 *   - @EnableAutoConfiguration  -> auto-configures embedded Tomcat, Jackson, etc.
 *   - @ComponentScan            -> scans this package + sub-packages
 *        (model, exception, repository, service, controller) for
 *        @Component / @Service / @Repository / @RestController classes
 *        and wires them together automatically.
 */
@SpringBootApplication
public class StudentCrudApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentCrudApiApplication.class, args);
        System.out.println("\n>>> Student CRUD API is running on http://localhost:8080/api/students\n");
    }
}
