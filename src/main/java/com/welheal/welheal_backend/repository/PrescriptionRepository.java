package com.welheal.welheal_backend.repository;

import com.welheal.welheal_backend.entity.Prescription;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrescriptionRepository
        extends JpaRepository<Prescription, Long> {

    // PATIENT PRESCRIPTIONS

    List<Prescription>
    findByPatientId(Long patientId);

    // DOCTOR PRESCRIPTIONS

    List<Prescription>
    findByDoctorId(Long doctorId);

    List<Prescription>
findByStatus(String status);
}