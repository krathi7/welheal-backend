package com.welheal.welheal_backend.service;

import com.welheal.welheal_backend.entity.PatientProfile;

import com.welheal.welheal_backend.repository.PatientProfileRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PatientProfileService {

    @Autowired
    private PatientProfileRepository patientProfileRepository;

    // SAVE PROFILE

   public PatientProfile saveProfile(

        PatientProfile patientProfile){

    // CHECK EXISTING PROFILE

    PatientProfile existingProfile =

            patientProfileRepository

            .findByUserId(

                    patientProfile
                    .getUser()
                    .getId()
            );

    // UPDATE EXISTING

    if(existingProfile != null){

        existingProfile.setAge(
                patientProfile.getAge()
        );

        existingProfile.setGender(
                patientProfile.getGender()
        );

        existingProfile.setBloodGroup(
                patientProfile.getBloodGroup()
        );

        existingProfile.setPhone(
                patientProfile.getPhone()
        );

        existingProfile.setAllergies(
                patientProfile.getAllergies()
        );

        existingProfile.setMedicalHistory(
                patientProfile.getMedicalHistory()
        );

        existingProfile.setEmergencyContact(
                patientProfile.getEmergencyContact()
        );

        return patientProfileRepository
                .save(existingProfile);
    }

    // NEW PROFILE

    return patientProfileRepository
            .save(patientProfile);
}

    // GET PROFILE

public PatientProfile getProfileByUserId(
        Long userId){

    return patientProfileRepository
            .findByUserId(userId);
}
// ALL PROFILES

public List<PatientProfile>
getAllProfiles(){

    return patientProfileRepository
            .findAll();
}
}