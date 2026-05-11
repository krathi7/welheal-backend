package com.welheal.welheal_backend.controller;

import com.welheal.welheal_backend.entity.Prescription;

import com.welheal.welheal_backend.service.PrescriptionService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
@CrossOrigin("*")
public class PrescriptionController {

    @Autowired
    private PrescriptionService
            prescriptionService;

    // SAVE PRESCRIPTION

    @PostMapping("/save")
    public Prescription savePrescription(

            @RequestBody Prescription
                    prescription){

        return prescriptionService
                .savePrescription(
                        prescription
                );
    }

    // PATIENT PRESCRIPTIONS

    @GetMapping("/patient/{patientId}")
    public List<Prescription>
    getPatientPrescriptions(

            @PathVariable Long patientId){

        return prescriptionService
                .getPatientPrescriptions(
                        patientId
                );
    }

    // DOCTOR PRESCRIPTIONS

    @GetMapping("/doctor/{doctorId}")
    public List<Prescription>
    getDoctorPrescriptions(

            @PathVariable Long doctorId){

        return prescriptionService
                .getDoctorPrescriptions(
                        doctorId
                );
    }

    // UPDATE PRESCRIPTION STATUS

@PutMapping("/{id}/status")
public Prescription updateStatus(

        @PathVariable Long id,

        @RequestParam String status){

    return prescriptionService
            .updateStatus(id,status);
}
// PHARMACY FETCH

// PHARMACY FETCH

@GetMapping("/pharmacy")
public List<Prescription>
getPharmacyPrescriptions(){

    return prescriptionService
            .getPharmacyPrescriptions();
}
}