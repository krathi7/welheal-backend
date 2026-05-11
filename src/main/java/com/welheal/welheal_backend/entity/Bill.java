package com.welheal.welheal_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bills")
public class Bill {

    @Id
    @GeneratedValue(
            strategy =
            GenerationType.IDENTITY
    )
    private Long id;

    private String patientId;

    @Column(length = 5000)
    private String medicines;

    private Double totalAmount;

    private String billDate;

    private String status;

    // GETTERS & SETTERS

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(
            String patientId) {

        this.patientId = patientId;
    }

    public String getMedicines() {
        return medicines;
    }

    public void setMedicines(
            String medicines) {

        this.medicines = medicines;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(
            Double totalAmount) {

        this.totalAmount = totalAmount;
    }

    public String getBillDate() {
        return billDate;
    }

    public void setBillDate(
            String billDate) {

        this.billDate = billDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(
            String status) {

        this.status = status;
    }
}