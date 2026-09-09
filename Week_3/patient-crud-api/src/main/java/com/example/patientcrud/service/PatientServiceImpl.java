package com.example.patientcrud.service;

import com.example.patientcrud.exception.PatientNotFoundException;
import com.example.patientcrud.model.Patient;
import com.example.patientcrud.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Service marks this as the SERVICE LAYER bean.
 *
 * DEPENDENCY INJECTION: PatientRepository is injected via the
 * constructor - this class never creates it manually, and never
 * needs to know it's backed by MongoDB specifically. It only
 * relies on the PatientRepository interface.
 */
@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    @Autowired
    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    @Override
    public Patient getPatientById(String id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(id));
    }

    @Override
    public Patient createPatient(Patient patient) {
        patient.setId(null); // let MongoDB generate a fresh ObjectId
        return patientRepository.save(patient);
    }

    @Override
    public Patient updatePatient(String id, Patient patient) {
        if (!patientRepository.existsById(id)) {
            throw new PatientNotFoundException(id);
        }
        patient.setId(id); // overwrite the SAME document, don't create a new one
        return patientRepository.save(patient);
    }

    @Override
    public void deletePatient(String id) {
        if (!patientRepository.existsById(id)) {
            throw new PatientNotFoundException(id);
        }
        patientRepository.deleteById(id);
    }

    // ---------- Custom query operations (Day 5) ----------

    @Override
    public List<Patient> getPatientsByName(String name) {
        return patientRepository.findByName(name);
    }

    @Override
    public Patient getPatientByEmail(String email) {
        return patientRepository.findByEmail(email)
                .orElseThrow(() -> new PatientNotFoundException("email=" + email));
    }

    @Override
    public List<Patient> getPatientsByStatus(String status) {
        return patientRepository.findByStatus(status);
    }

    @Override
    public List<Patient> searchPatientsByName(String keyword) {
        return patientRepository.findByNameContainingIgnoreCase(keyword);
    }

    @Override
    public List<Patient> getPatientsSortedByName() {
        return patientRepository.findAllByOrderByNameAsc();
    }

    @Override
    public List<Patient> getPatientsSortedByAgeDesc() {
        return patientRepository.findAllByOrderByAgeDesc();
    }
}
