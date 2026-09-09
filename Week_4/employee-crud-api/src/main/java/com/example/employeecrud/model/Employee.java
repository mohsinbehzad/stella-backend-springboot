package com.example.employeecrud.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * LOMBOK annotations replace hundreds of lines of boilerplate:
 *
 * @Data            -> generates getters, setters, toString(), equals(),
 *                     hashCode() for every field automatically
 * @NoArgsConstructor -> generates an empty constructor (needed by
 *                     Jackson/MongoDB to build objects from JSON/BSON)
 * @AllArgsConstructor -> generates a constructor with every field
 * @Builder          -> generates a fluent builder, e.g.
 *                     Employee.builder().name("Ali").salary(50000.0).build()
 *
 * Without Lombok, we'd hand-write all of these ourselves (as we did in
 * earlier weeks' Student/Patient models).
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
    private String phone;
    private String department;
}
