package com.welheal.welheal_backend.repository;

import com.welheal.welheal_backend.entity.Emergency;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmergencyRepository
extends JpaRepository<Emergency,Long> {

    List<Emergency>
    findByStatus(String status);
}