package com.pm.patient_service.mapper;

import com.pm.patient_service.dto.PatientRequest;
import com.pm.patient_service.dto.PatientResponse;
import com.pm.patient_service.model.Patient;

import java.time.LocalDate;

public class PatientMapper {

    public static PatientResponse toDTO(Patient patient) {
        PatientResponse patientResponse = new PatientResponse();
        patientResponse.setId(patient.getId().toString());
        patientResponse.setName(patient.getName());
        patientResponse.setEmail(patient.getEmail());
        patientResponse.setAddress(patient.getAddress());
        patientResponse.setDateOfBirth(patient.getDateOfBirth().toString());

        return patientResponse;
    }

    public static Patient toModel(PatientRequest patientRequest) {
        Patient patient = new Patient();
        patient.setName(patientRequest.getName());
        patient.setEmail(patientRequest.getEmail());
        patient.setAddress(patientRequest.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientRequest.getDateOfBirth()));
        patient.setRegisteredDate(LocalDate.parse(patientRequest.getRegisteredDate()));

        return patient;
    }
}
