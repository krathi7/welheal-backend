package com.welheal.welheal_backend.repository;

import com.welheal.welheal_backend.entity.DoctorProfile;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorProfileRepository
        extends JpaRepository<DoctorProfile, Long> {

    // FETCH PROFILE USING USER ID

    DoctorProfile findByUserId(Long userId);
}