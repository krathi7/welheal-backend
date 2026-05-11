package com.welheal.welheal_backend.repository;

import com.welheal.welheal_backend.entity.Appointment;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {

    // PATIENT APPOINTMENTS

    List<Appointment>
    findByPatientId(Long patientId);

    // DOCTOR APPOINTMENTS

    List<Appointment>
    findByDoctorId(Long doctorId);
}