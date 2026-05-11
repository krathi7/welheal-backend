package com.welheal.welheal_backend.repository;

import com.welheal.welheal_backend.entity.Task;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository
extends JpaRepository<Task,Long>{

    // DOCTOR TASKS

    List<Task>
    findByDoctorId(Long doctorId);
}