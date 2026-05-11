package com.welheal.welheal_backend.service;

import com.welheal.welheal_backend.entity.Emergency;

import com.welheal.welheal_backend.repository.EmergencyRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class EmergencyService {

    @Autowired
    private EmergencyRepository
    emergencyRepository;

    // ADD EMERGENCY

    public Emergency addEmergency(
            Emergency emergency){

        emergency.setStatus("Active");

        return emergencyRepository
                .save(emergency);
    }

    // FETCH ACTIVE

    public List<Emergency>
    getActiveEmergencies(){

        return emergencyRepository
                .findByStatus("Active");
    }

    // END EMERGENCY

    public Emergency endEmergency(
            Long id){

        Emergency emergency =
                emergencyRepository
                .findById(id)
                .orElse(null);

        if(emergency != null){

            emergency.setStatus(
                    "Ended"
            );

            return emergencyRepository
                    .save(emergency);
        }

        return null;
    }
}