package com.example.demoo.service;


import com.example.demoo.model.CustomerBill;
import com.example.demoo.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BillService {

    @Autowired
    private BillRepository repository;

    // Fixed rate: ₹7 per unit
    private final double RATE_PER_UNIT = 7.0;

    public CustomerBill updateUnitsAndCalculate(String meterNumber, int units) {
        // 1. Find the customer by meter number
        CustomerBill bill = repository.findByMeterNumber(meterNumber)
                .orElseThrow();

        // 2. Set new units and calculate total
        bill.setUnitsConsumed(units);
        bill.setTotalBill(units * RATE_PER_UNIT);

        // 3. Save back to database
        return repository.save(bill);
    }
}
