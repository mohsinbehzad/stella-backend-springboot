package com.example.patientcrud.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * @Document(collection = "patients") maps this class to the
 * "patients" collection in MongoDB (a collection = MongoDB's
 * version of a SQL table).
 *
 * @Id marks the primary key. MongoDB auto-generates this as an
 * ObjectId, represented as a String on the Java side.
 *
 * "status" represents where the patient currently is in their
 * treatment, e.g. "Admitted", "Discharged", "Under Observation".
 * It's a plain String here (not an enum) to keep things simple -
 * you could upgrade it to an enum later for stricter validation.
 */
@Document(collection = "patients")
public class Patient {

    @Id
    private String id;
    private String name;
    private int age;
    private String email;
    private String phone;
    private String status; // e.g. "Admitted", "Discharged", "Under Observation"

    public Patient() {
    }

    public Patient(String id, String name, int age, String email, String phone, String status) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
        this.phone = phone;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
