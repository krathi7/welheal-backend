package com.welheal.welheal_backend.controller;

import com.welheal.welheal_backend.entity.Appointment;

import com.welheal.welheal_backend.service.AppointmentService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin("*")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    // BOOK APPOINTMENT

    @PostMapping("/book")
    public Appointment bookAppointment(
            @RequestBody Appointment appointment){

        return appointmentService
                .bookAppointment(appointment);
    }

    // PATIENT APPOINTMENTS

    @GetMapping("/patient/{patientId}")
    public List<Appointment>
    getPatientAppointments(
            @PathVariable Long patientId){

        return appointmentService
                .getPatientAppointments(patientId);
    }

    // DOCTOR APPOINTMENTS

    @GetMapping("/doctor/{doctorId}")
    public List<Appointment>
    getDoctorAppointments(
            @PathVariable Long doctorId){

        return appointmentService
                .getDoctorAppointments(doctorId);
    }
    @PutMapping("/{id}/status")
public Appointment updateStatus(

        @PathVariable Long id,

        @RequestParam String status){

    return appointmentService
            .updateStatus(id,status);
}
// ALL APPOINTMENTS

@GetMapping
public List<Appointment>
getAllAppointments(){

    return appointmentService
            .getAllAppointments();
}
}