package com.example.studentcrud.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * @Document(collection = "students") tells Spring Data MongoDB
 * that objects of this class are stored in the "students"
 * COLLECTION inside your MongoDB database (a "collection" is
 * MongoDB's equivalent of a SQL "table").
 *
 * @Id marks the primary key field. MongoDB's default ID type is
 * an ObjectId, which Spring Data maps to a String on the Java
 * side (e.g. "64f1b2c3d4e5f6a7b8c9d0e1") - notice this is a
 * String now, NOT a Long like the in-memory version used.
 *
 * Every Student object saved via the repository becomes one
 * JSON-like BSON DOCUMENT in the collection, e.g.:
 * {
 *   "_id": "64f1b2c3d4e5f6a7b8c9d0e1",
 *   "name": "Ali Khan",
 *   "age": 21,
 *   "email": "ali@example.com"
 * }
 */
@Document(collection = "students")
public class Student {

    @Id
    private String id;
    private String name;
    private int age;
    private String email;

    public Student() {
    }

    public Student(String id, String name, int age, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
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
}
