package com.company.patientservice.repository;

import com.company.patientservice.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PatientRepository extends JpaRepository<Patient, UUID> {
    /*
        By extending JpaRepository, Spring Data JPA provides standard operations such as:
        Method	        Purpose
        save()	        Insert or update a patient
        findById()	    Find patient using UUID
        findAll()	    Retrieve all patients
        deleteById()	Delete a patient
        existsById()	Check whether a patient exists
        count()	        Count patients
    */
}
