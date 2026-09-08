package com.example.studentcrud.service;

import com.example.studentcrud.exception.StudentNotFoundException;
import com.example.studentcrud.model.Student;
import com.example.studentcrud.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Service marks this as the SERVICE LAYER bean.
 *
 * DEPENDENCY INJECTION: StudentRepository is now backed by
 * MongoDB (Spring Data auto-generates the implementation), but
 * this class doesn't know or care - it only depends on the
 * StudentRepository INTERFACE, exactly like before. That's why
 * almost nothing changed here except id: Long -> id: String.
 */
@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll(); // built into MongoRepository
    }

    @Override
    public Student getStudentById(String id) {
        return studentRepository.findById(id) // built into MongoRepository
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    @Override
    public Student createStudent(Student student) {
        student.setId(null); // let MongoDB generate a fresh ObjectId
        return studentRepository.save(student); // built into MongoRepository
    }

    @Override
    public Student updateStudent(String id, Student student) {
        if (!studentRepository.existsById(id)) { // built into MongoRepository
            throw new StudentNotFoundException(id);
        }
        student.setId(id); // make sure we overwrite the SAME document
        return studentRepository.save(student); // save() also handles updates
    }

    @Override
    public void deleteStudent(String id) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        studentRepository.deleteById(id); // built into MongoRepository
    }
}
