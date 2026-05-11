package com.welheal.welheal_backend.service;

import com.welheal.welheal_backend.entity.Task;

import com.welheal.welheal_backend.repository.TaskRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    // ADD TASK

    public Task addTask(
            Task task){

        task.setStatus(
                "Pending"
        );

        return taskRepository
                .save(task);
    }

    // ALL TASKS

    public List<Task>
    getAllTasks(){

        return taskRepository
                .findAll();
    }

    // DOCTOR TASKS

    public List<Task>
    getDoctorTasks(
            Long doctorId){

        return taskRepository
                .findByDoctorId(
                        doctorId
                );
    }

    // COMPLETE TASK

    public Task completeTask(
            Long id){

        Task task =
                taskRepository
                .findById(id)
                .orElse(null);

        if(task != null){

            task.setStatus(
                    "Completed"
            );

            return taskRepository
                    .save(task);
        }

        return null;
    }
}