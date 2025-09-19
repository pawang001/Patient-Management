package com.pm.patient_service.service;

import com.pm.patient_service.dto.PatientRequest;
import com.pm.patient_service.dto.PatientResponse;
import com.pm.patient_service.exception.EmailAlreadyExistsException;
import com.pm.patient_service.exception.PatientNotFoundException;
import com.pm.patient_service.grpc.BillingServiceGrpcClient;
import com.pm.patient_service.kafka.KafkaProducer;
import com.pm.patient_service.mapper.PatientMapper;
import com.pm.patient_service.model.Patient;
import com.pm.patient_service.repo.PatientRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class PatientService {

    @Autowired
    private PatientRepo patientRepo;
    @Autowired
    private BillingServiceGrpcClient billingServiceGrpcClient;
    @Autowired
    private KafkaProducer kafkaProducer;

    public List<PatientResponse> getPatients() {
        List<Patient> patients = patientRepo.findAll();
        // List<PatientResponse> patientResponseList = patients.stream().map(patient -> PatientMapper.toDTO(patient)).toList(); // Another way
        return patients.stream().map(PatientMapper::toDTO).toList();
    }

    public PatientResponse createPatient(PatientRequest request) {
        if (patientRepo.existsByEmail(request.getEmail())) {
            throw new
                    EmailAlreadyExistsException("A patient with this email already exists" + request.getEmail());
        }
        Patient newPatient = patientRepo.save(PatientMapper.toModel(request));
        billingServiceGrpcClient.createBillingAccount(newPatient.getId().toString(), newPatient.getName(), newPatient.getEmail());

        kafkaProducer.sendEvent(newPatient);

        return PatientMapper.toDTO(newPatient);
    }

    public PatientResponse updatePatient(UUID id, PatientRequest patientRequest) {
        Patient patient = patientRepo.findById(id).orElseThrow(
                () -> new PatientNotFoundException("Patient not found with ID: " + id));

        if (patientRepo.existsByEmailAndIdNot(patientRequest.getEmail(), id)) {
            throw new
                    EmailAlreadyExistsException("A patient with this email already exists" + patientRequest.getEmail());
        }

        patient.setName(patientRequest.getName());
        patient.setEmail(patientRequest.getEmail());
        patient.setAddress(patientRequest.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientRequest.getDateOfBirth()));

        Patient updatedPatient = patientRepo.save(patient);
        return PatientMapper.toDTO(updatedPatient);
    }

    public void deletePatient(UUID id) {
        patientRepo.deleteById(id);
    }
}
