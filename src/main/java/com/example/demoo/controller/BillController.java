package com.example.demoo.controller;


import com.example.demoo.model.CustomerBill;
import com.example.demoo.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bill")
public class BillController {

    @Autowired
    private BillService billService;

    // Endpoint: POST http://localhost:8080/api/bill/update
    @PostMapping("/update")
    public ResponseEntity<CustomerBill> updateBill(
            @RequestParam String meterNumber,
            @RequestParam int units) {

        CustomerBill updatedBill = billService.updateUnitsAndCalculate(meterNumber, units);
        return ResponseEntity.ok(updatedBill);
    }
}