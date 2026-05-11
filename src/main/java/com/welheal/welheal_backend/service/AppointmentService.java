package com.welheal.welheal_backend.service;

import com.welheal.welheal_backend.entity.Appointment;

import com.welheal.welheal_backend.repository.AppointmentRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    // BOOK APPOINTMENT

    public Appointment bookAppointment(
            Appointment appointment){

        appointment.setStatus("Upcoming");

        return appointmentRepository
                .save(appointment);
    }

    // PATIENT APPOINTMENTS

    public List<Appointment>
    getPatientAppointments(Long patientId){

        return appointmentRepository
                .findByPatientId(patientId);
    }

    // DOCTOR APPOINTMENTS

    public List<Appointment>
    getDoctorAppointments(Long doctorId){

        return appointmentRepository
                .findByDoctorId(doctorId);
    }
    // UPDATE STATUS

public Appointment updateStatus(
        Long appointmentId,
        String status){

    Appointment appointment =
            appointmentRepository
            .findById(appointmentId)
            .orElse(null);

    if(appointment != null){

        appointment.setStatus(status);

        return appointmentRepository
                .save(appointment);
    }

    return null;
}
// ALL APPOINTMENTS

public List<Appointment>
getAllAppointments(){

    return appointmentRepository
            .findAll();
}
}