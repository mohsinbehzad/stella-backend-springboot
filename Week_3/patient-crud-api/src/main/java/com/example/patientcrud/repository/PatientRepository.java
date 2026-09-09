package com.example.patientcrud.repository;

import com.example.patientcrud.model.Patient;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

/**
 * MongoRepository<Patient, String> gives us save(), findAll(),
 * findById(), deleteById(), existsById() automatically - no
 * implementation needed for those.
 *
 * CUSTOM QUERIES (Day 5 topic): Spring Data MongoDB can generate
 * a working query just from the METHOD NAME, using a convention
 * called "query derivation". We never write the actual MongoDB
 * query ourselves - Spring parses the method name and builds it.
 *
 *   findByX          -> WHERE x = ?
 *   findByXContaining -> WHERE x LIKE %?%   (partial match / search)
 *   findByXIgnoreCase -> case-insensitive match
 *   OrderByXAsc/Desc  -> adds sorting to the query
 *
 * You can mix these building blocks together, as shown below.
 */
public interface PatientRepository extends MongoRepository<Patient, String> {

    // findByName("John Doe") -> exact match on the name field
    List<Patient> findByName(String name);

    // findByEmail("john@example.com") -> exact match, single result expected
    // since email is expected to be unique per patient
    Optional<Patient> findByEmail(String email);

    // findByStatus("Admitted") -> all patients with that exact status
    List<Patient> findByStatus(String status);

    // SEARCHING: partial, case-insensitive match on name.
    // e.g. findByNameContainingIgnoreCase("ali") matches
    // "Ali Khan", "Natalia", "Khalid" etc.
    List<Patient> findByNameContainingIgnoreCase(String keyword);

    // SORTING: returns every patient ordered by name, A-Z
    List<Patient> findAllByOrderByNameAsc();

    // SORTING: returns every patient ordered by age, oldest first
    List<Patient> findAllByOrderByAgeDesc();
}
