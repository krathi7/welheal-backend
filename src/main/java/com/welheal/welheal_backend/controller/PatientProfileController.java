package com.welheal.welheal_backend.controller;

import com.welheal.welheal_backend.entity.PatientProfile;

import com.welheal.welheal_backend.service.PatientProfileService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patient-profile")
@CrossOrigin("*")

public class PatientProfileController {

    @Autowired
    private PatientProfileService
            patientProfileService;

    // SAVE PROFILE

    @PostMapping("/save")

    public PatientProfile saveProfile(

            @RequestBody
            PatientProfile patientProfile){

        return patientProfileService
                .saveProfile(
                        patientProfile
                );
    }

    // FETCH PROFILE

    @GetMapping("/{userId}")

    public PatientProfile getProfile(

            @PathVariable
            Long userId){

        return patientProfileService
                .getProfileByUserId(
                        userId
                );
    }

    // ALL PROFILES

    @GetMapping("/all")

    public List<PatientProfile>
    getAllProfiles(){

        return patientProfileService
                .getAllProfiles();
    }
}