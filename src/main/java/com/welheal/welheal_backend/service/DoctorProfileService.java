package com.welheal.welheal_backend.service;

import com.welheal.welheal_backend.entity.DoctorProfile;

import com.welheal.welheal_backend.repository.DoctorProfileRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorProfileService {

    @Autowired
    private DoctorProfileRepository doctorProfileRepository;

    // SAVE PROFILE

    public DoctorProfile saveProfile(
            DoctorProfile doctorProfile){

        return doctorProfileRepository
                .save(doctorProfile);
    }

    // FETCH PROFILE

    public DoctorProfile getProfileByUserId(
            Long userId){

        return doctorProfileRepository
                .findByUserId(userId);
    }

    // FETCH ALL DOCTORS

    public List<DoctorProfile> getAllDoctors(){

        return doctorProfileRepository.findAll();
    }
}