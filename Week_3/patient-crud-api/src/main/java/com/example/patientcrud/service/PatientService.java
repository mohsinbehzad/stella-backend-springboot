package com.example.patientcrud.service;

import com.example.patientcrud.model.Patient;

import java.util.List;

/**
 * SERVICE LAYER contract - business logic sits here, between
 * Controller (HTTP) and Repository (MongoDB access).
 */
public interface PatientService {
    List<Patient> getAllPatients();
    Patient getPatientById(String id);
    Patient createPatient(Patient patient);
    Patient updatePatient(String id, Patient patient);
    void deletePatient(String id);

    // Custom query operations (Day 5)
    List<Patient> getPatientsByName(String name);
    Patient getPatientByEmail(String email);
    List<Patient> getPatientsByStatus(String status);
    List<Patient> searchPatientsByName(String keyword);
    List<Patient> getPatientsSortedByName();
    List<Patient> getPatientsSortedByAgeDesc();
}
