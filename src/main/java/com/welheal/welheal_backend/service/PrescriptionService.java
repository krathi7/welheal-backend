package com.welheal.welheal_backend.service;

import com.welheal.welheal_backend.entity.Prescription;

import com.welheal.welheal_backend.repository.PrescriptionRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrescriptionService {

    @Autowired
    private PrescriptionRepository
            prescriptionRepository;

    // SAVE PRESCRIPTION

    public Prescription savePrescription(
            Prescription prescription){

        return prescriptionRepository
                .save(prescription);
    }

    // FETCH PATIENT PRESCRIPTIONS

    public List<Prescription>
    getPatientPrescriptions(
            Long patientId){

        return prescriptionRepository
                .findByPatientId(patientId);
    }

    // FETCH DOCTOR PRESCRIPTIONS

    public List<Prescription>
    getDoctorPrescriptions(
            Long doctorId){

        return prescriptionRepository
                .findByDoctorId(doctorId);
    }
    // UPDATE STATUS

public Prescription updateStatus(

        Long prescriptionId,

        String status){

    Prescription prescription =
            prescriptionRepository
            .findById(prescriptionId)
            .orElse(null);

    if(prescription != null){

        prescription.setStatus(status);

        return prescriptionRepository
                .save(prescription);
    }

    return null;
}


// PHARMACY PRESCRIPTIONS

public List<Prescription>
getPharmacyPrescriptions(){

    return prescriptionRepository
            .findByStatus(
                    "SentToPharmacy"
            );
}
}