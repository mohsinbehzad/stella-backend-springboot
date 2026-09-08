package com.example.studentcrud.service;

import com.example.studentcrud.model.Student;

import java.util.List;

/**
 * Same interface as before - the SERVICE LAYER contract didn't
 * change in spirit when we moved to MongoDB. The only difference
 * is the id type: String (MongoDB ObjectId) instead of Long.
 */
public interface StudentService {
    List<Student> getAllStudents();
    Student getStudentById(String id);
    Student createStudent(Student student);
    Student updateStudent(String id, Student student);
    void deleteStudent(String id);
}
