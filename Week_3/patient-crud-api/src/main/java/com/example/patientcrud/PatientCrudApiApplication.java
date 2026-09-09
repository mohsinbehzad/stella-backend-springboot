package com.example.patientcrud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @SpringBootApplication combines @Configuration,
 * @EnableAutoConfiguration, and @ComponentScan - Spring scans
 * this package and sub-packages (model, exception, repository,
 * service, controller) and wires everything together.
 */
@SpringBootApplication
public class PatientCrudApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(PatientCrudApiApplication.class, args);
        System.out.println("\n>>> Patient CRUD API is running on http://localhost:8080/api/patients\n");
    }
}
