package com.welheal.welheal_backend.controller;

import com.welheal.welheal_backend.entity.Task;

import com.welheal.welheal_backend.service.TaskService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin("*")

public class TaskController {

    @Autowired
    private TaskService taskService;

    // ADD TASK

    @PostMapping

    public Task addTask(

            @RequestBody Task task){

        return taskService
                .addTask(task);
    }

    // ALL TASKS

    @GetMapping

    public List<Task>
    getAllTasks(){

        return taskService
                .getAllTasks();
    }

    // DOCTOR TASKS

    @GetMapping("/doctor/{doctorId}")

    public List<Task>
    getDoctorTasks(

            @PathVariable
            Long doctorId){

        return taskService
                .getDoctorTasks(
                        doctorId
                );
    }

    // COMPLETE TASK

    @PutMapping("/{id}/complete")

    public Task completeTask(

            @PathVariable
            Long id){

        return taskService
                .completeTask(id);
    }
}