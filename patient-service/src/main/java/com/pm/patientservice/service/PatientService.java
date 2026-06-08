package com.pm.patientservice.service;

import com.pm.patientservice.Dto.PatientResponseDto;
import com.pm.patientservice.model.Patient;
import com.pm.patientservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private PatientRepository patientRepository;
    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<PatientResponseDto> getAllPatients() {

        List<Patient> patients = patientRepository.findAll();
        return patients.stream().map(eachPatient ->  PatientResponseDto.builder().
                id(eachPatient.getId().toString()).name(eachPatient.getName())
                .dateOfBirth(eachPatient.getDateOfBirth().toString())
                .address(eachPatient.getAddress())
                .email(eachPatient.getEmail()).build()
        ).toList();
    }

}
