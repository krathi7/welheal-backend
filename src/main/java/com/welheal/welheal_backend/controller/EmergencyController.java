package com.welheal.welheal_backend.controller;

import com.welheal.welheal_backend.entity.Emergency;

import com.welheal.welheal_backend.service.EmergencyService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api/emergencies")

@CrossOrigin("*")

public class EmergencyController {

    @Autowired
    private EmergencyService
    emergencyService;

    // ADD

    @PostMapping

    public Emergency addEmergency(

            @RequestBody Emergency emergency){

        return emergencyService
                .addEmergency(emergency);
    }

    // GET ACTIVE

    @GetMapping

    public List<Emergency>
    getActiveEmergencies(){

        return emergencyService
                .getActiveEmergencies();
    }

    // END

    @PutMapping("/{id}/end")

    public Emergency endEmergency(

            @PathVariable Long id){

        return emergencyService
                .endEmergency(id);
    }
}