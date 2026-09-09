package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * The resource we're protecting. Same idea as Week 4's Employee, kept
 * here so this project is self-contained - the new part this week
 * isn't the Employee model itself, it's WHO is allowed to touch it
 * (see SecurityConfig for the exact rules per role).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "employees")
public class Employee {

    @Id
    private String id;
    private String name;
    private String email;
    private Double salary;
    private String department;
}
