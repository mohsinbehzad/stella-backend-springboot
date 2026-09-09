package com.example.patientcrud.controller;

import com.example.patientcrud.model.Patient;
import com.example.patientcrud.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @RestController + @RequestMapping("/api/patients") -> every
 * endpoint below is prefixed with /api/patients and returns JSON.
 */
@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    @Autowired
    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // ---------------- Standard CRUD ----------------

    // GET /api/patients -> 200 OK
    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }

    // GET /api/patients/{id} -> 200 OK or 404
    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable String id) {
        return ResponseEntity.ok(patientService.getPatientById(id));
    }

    // POST /api/patients -> 201 Created
    @PostMapping
    public ResponseEntity<Patient> createPatient(@RequestBody Patient patient) {
        Patient created = patientService.createPatient(patient);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUT /api/patients/{id} -> 200 OK or 404
    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable String id, @RequestBody Patient patient) {
        return ResponseEntity.ok(patientService.updatePatient(id, patient));
    }

    // DELETE /api/patients/{id} -> 204 No Content or 404
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable String id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    // ---------------- Custom queries (Day 5) ----------------

    // GET /api/patients/by-name/{name} -> exact name match
    // e.g. /api/patients/by-name/Ali%20Khan
    @GetMapping("/by-name/{name}")
    public ResponseEntity<List<Patient>> getPatientsByName(@PathVariable String name) {
        return ResponseEntity.ok(patientService.getPatientsByName(name));
    }

    // GET /api/patients/by-email/{email} -> exact email match
    @GetMapping("/by-email/{email}")
    public ResponseEntity<Patient> getPatientByEmail(@PathVariable String email) {
        return ResponseEntity.ok(patientService.getPatientByEmail(email));
    }

    // GET /api/patients/by-status/{status} -> e.g. /by-status/Admitted
    @GetMapping("/by-status/{status}")
    public ResponseEntity<List<Patient>> getPatientsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(patientService.getPatientsByStatus(status));
    }

    // ---------------- Searching ----------------

    // GET /api/patients/search?keyword=ali -> partial, case-insensitive
    // name search, e.g. matches "Ali Khan", "Khalid", "Natalia"
    @GetMapping("/search")
    public ResponseEntity<List<Patient>> searchPatientsByName(@RequestParam String keyword) {
        return ResponseEntity.ok(patientService.searchPatientsByName(keyword));
    }

    // ---------------- Sorting ----------------

    // GET /api/patients/sorted?by=name  -> A-Z by name
    // GET /api/patients/sorted?by=age   -> oldest first
    @GetMapping("/sorted")
    public ResponseEntity<List<Patient>> getPatientsSorted(@RequestParam(defaultValue = "name") String by) {
        if (by.equalsIgnoreCase("age")) {
            return ResponseEntity.ok(patientService.getPatientsSortedByAgeDesc());
        }
        return ResponseEntity.ok(patientService.getPatientsSortedByName());
    }
}
