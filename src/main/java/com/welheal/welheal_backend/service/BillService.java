package com.welheal.welheal_backend.service;

import com.welheal.welheal_backend.entity.Bill;

import com.welheal.welheal_backend.repository.BillRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    // SAVE BILL

    public Bill saveBill(Bill bill){

        return billRepository.save(bill);
    }

    // FETCH ALL BILLS

    public List<Bill> getAllBills(){

        return billRepository.findAll();
    }

    // SEARCH USING PATIENT ID

    public List<Bill>
    getBillsByPatientId(

            String patientId){

        return billRepository
                .findByPatientId(
                        patientId
                );
    }

    // MARK PAID

    public Bill markPaid(Long id){

        Bill bill =
                billRepository
                .findById(id)
                .orElse(null);

        if(bill != null){

            bill.setStatus("Paid");

            return billRepository
                    .save(bill);
        }

        return null;
    }
}