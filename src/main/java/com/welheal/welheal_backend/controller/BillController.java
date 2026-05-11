package com.welheal.welheal_backend.controller;

import com.welheal.welheal_backend.entity.Bill;

import com.welheal.welheal_backend.service.BillService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin("*")
public class BillController {

    @Autowired
    private BillService billService;

    // SAVE BILL

    @PostMapping("/save")
    public Bill saveBill(
            @RequestBody Bill bill){

        return billService
                .saveBill(bill);
    }

    // FETCH ALL BILLS

    @GetMapping
    public List<Bill> getAllBills(){

        return billService
                .getAllBills();
    }

    // SEARCH USING PATIENT ID

    @GetMapping("/patient/{patientId}")
    public List<Bill>
    getBillsByPatientId(

            @PathVariable
            String patientId){

        return billService
                .getBillsByPatientId(
                        patientId
                );
    }

    // MARK PAID

    @PutMapping("/{id}/paid")
    public Bill markPaid(

            @PathVariable Long id){

        return billService
                .markPaid(id);
    }
}