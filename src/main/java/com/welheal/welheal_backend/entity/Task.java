package com.welheal.welheal_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tasks")

public class Task {

    @Id
    @GeneratedValue(
            strategy =
            GenerationType.IDENTITY
    )

    private Long id;

    private String taskTitle;

    private String taskDate;

    private String taskTime;

    private String status;

    @ManyToOne

    @JoinColumn(name = "doctor_id")

    private User doctor;

    // GETTERS & SETTERS

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTaskTitle() {
        return taskTitle;
    }

    public void setTaskTitle(
            String taskTitle) {

        this.taskTitle =
                taskTitle;
    }

    public String getTaskDate() {
        return taskDate;
    }

    public void setTaskDate(
            String taskDate) {

        this.taskDate =
                taskDate;
    }

    public String getTaskTime() {
        return taskTime;
    }

    public void setTaskTime(
            String taskTime) {

        this.taskTime =
                taskTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(
            String status) {

        this.status = status;
    }

    public User getDoctor() {
        return doctor;
    }

    public void setDoctor(
            User doctor) {

        this.doctor = doctor;
    }
}