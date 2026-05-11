package com.welheal.welheal_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name="emergencies")

public class Emergency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String patientName;

    private String room;

    private String conditionDetails;

    private String priority;

    private String status;

    // GETTERS & SETTERS

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(
            String patientName) {

        this.patientName = patientName;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public String getConditionDetails() {
        return conditionDetails;
    }

    public void setConditionDetails(
            String conditionDetails) {

        this.conditionDetails =
                conditionDetails;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(
            String priority) {

        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(
            String status) {

        this.status = status;
    }
}