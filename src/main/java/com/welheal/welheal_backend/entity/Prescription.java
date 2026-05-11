package com.welheal.welheal_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "prescriptions")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String medicines;

    private String dosage;

    private String notes;
    

    private String status = "Pending";

    private String prescriptionDate;

    // PATIENT

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private User patient;

    // DOCTOR

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private User doctor;

    // APPOINTMENT

    @OneToOne
    @JoinColumn(name = "appointment_id")
    private Appointment appointment;

    // GETTERS & SETTERS

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMedicines() {
        return medicines;
    }

    public void setMedicines(String medicines) {
        this.medicines = medicines;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public User getPatient() {
        return patient;
    }

    public void setPatient(User patient) {
        this.patient = patient;
    }

    public User getDoctor() {
        return doctor;
    }

    public void setDoctor(User doctor) {
        this.doctor = doctor;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public void setAppointment(
            Appointment appointment) {

        this.appointment = appointment;
    }

    public String getPrescriptionDate() {
    return prescriptionDate;
}

public void setPrescriptionDate(
        String prescriptionDate) {

    this.prescriptionDate =
            prescriptionDate;
}
}