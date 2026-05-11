package com.welheal.welheal_backend.repository;

import com.welheal.welheal_backend.entity.Bill;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BillRepository
        extends JpaRepository<Bill, Long> {

    // SEARCH USING PATIENT ID

    List<Bill>
    findByPatientId(String patientId);
}