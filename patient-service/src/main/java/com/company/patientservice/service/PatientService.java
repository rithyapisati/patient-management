package com.company.patientservice.service;


import com.company.patientservice.dto.PatientResponseDTO;
import com.company.patientservice.mapper.PatientMapper;
import com.company.patientservice.model.Patient;
import com.company.patientservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
//    Business logic and DTO conversion

    private final PatientRepository patientRepository;

//    Dependency Injection
    public PatientService(PatientRepository patientRepository){
        this.patientRepository = patientRepository;
    }

    public List<PatientResponseDTO> getPatients(){
        List<Patient> patients = patientRepository.findAll();

//        .map(PatientMapper::toDTO) is equivalent to .map(patient -> PatientMapper.toDTO(patient))

        return patients.stream().
                map(PatientMapper::toDTO).
                toList();
    }
}
