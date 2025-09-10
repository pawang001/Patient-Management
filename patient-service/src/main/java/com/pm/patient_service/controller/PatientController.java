package com.pm.patient_service.controller;

import com.pm.patient_service.dto.PatientRequest;
import com.pm.patient_service.dto.PatientResponse;
import com.pm.patient_service.service.PatientService;
import com.pm.patient_service.validators.CreatePatientValidationGroup;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.groups.Default;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/patients")
@Tag(name = "Patient", description = "API for managing Patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    // http://localhost:4000/h2-console
    // http://localhost:4000/patients
    @GetMapping
    @Operation(summary = "Get Patients")
    public ResponseEntity<List<PatientResponse>> getPatients() {
        List<PatientResponse> patientResponseList = patientService.getPatients();
        return ResponseEntity.ok().body(patientResponseList);
    }

    @PostMapping
    @Operation(summary = "Create a new Patient")
    public ResponseEntity<PatientResponse> createPatient(@Validated({Default.class, CreatePatientValidationGroup.class}) @RequestBody PatientRequest patientRequest) {
        PatientResponse patientResponse = patientService.createPatient(patientRequest);
        return ResponseEntity.ok().body(patientResponse);
    }

    // http://localhost:4000/patients/id
    @PutMapping("/{id}")
    @Operation(summary = "Update existing Patient")
    public ResponseEntity<PatientResponse> updatePatient(@PathVariable UUID id, @Validated({Default.class}) @RequestBody PatientRequest patientRequest) {
        PatientResponse patientResponse = patientService.updatePatient(id, patientRequest);
        return ResponseEntity.ok().body(patientResponse);
    }

    // http://localhost:4000/patients/id
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete existing Patient")
    public ResponseEntity<Void> deletePatient(@PathVariable UUID id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }
}
