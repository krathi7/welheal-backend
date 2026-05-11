package com.welheal.welheal_backend.controller;

import com.welheal.welheal_backend.entity.DoctorProfile;

import com.welheal.welheal_backend.service.DoctorProfileService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctor-profile")
@CrossOrigin("*")
public class DoctorProfileController {

    @Autowired
    private DoctorProfileService doctorProfileService;

    // SAVE PROFILE

    @PostMapping("/save")
    public DoctorProfile saveProfile(
            @RequestBody DoctorProfile doctorProfile){

        return doctorProfileService
                .saveProfile(doctorProfile);
    }

    // FETCH SINGLE PROFILE

    @GetMapping("/{userId}")
    public DoctorProfile getProfile(
            @PathVariable Long userId){

        return doctorProfileService
                .getProfileByUserId(userId);
    }

    // FETCH ALL DOCTORS

    @GetMapping("/all")
    public List<DoctorProfile> getAllDoctors(){

        return doctorProfileService
                .getAllDoctors();
    }
}