package com.example.studentcrud.repository;

import com.example.studentcrud.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * MongoRepository<Student, String> means:
 *   - Student  -> the type of document this repository manages
 *   - String   -> the type of the @Id field in Student
 *
 * By simply EXTENDING this interface (no method bodies needed!),
 * Spring Data MongoDB automatically generates a working
 * implementation at runtime, giving us for free:
 *
 *   save(Student)          - insert or update a document
 *   findAll()               - List<Student> of every document
 *   findById(String id)      - Optional<Student>
 *   deleteById(String id)
 *   existsById(String id)
 *   count(), delete(), etc.
 *
 * No @Repository annotation is needed here either - Spring Data
 * detects interfaces extending MongoRepository automatically and
 * creates a bean for them. This single interface REPLACES what
 * used to be StudentRepository (interface) + InMemoryStudentRepository
 * (hand-written HashMap implementation) combined.
 */
public interface StudentRepository extends MongoRepository<Student, String> {
}
