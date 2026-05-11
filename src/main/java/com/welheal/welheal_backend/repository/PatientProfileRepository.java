package com.welheal.welheal_backend.repository;

import com.welheal.welheal_backend.entity.PatientProfile;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientProfileRepository
        extends JpaRepository<PatientProfile, Long> {
            PatientProfile findByUserId(Long userId);

}