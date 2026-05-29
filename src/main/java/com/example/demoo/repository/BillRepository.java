package com.example.demoo.repository;


import com.example.demoo.model.CustomerBill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface BillRepository extends JpaRepository<CustomerBill, Long> {
    // Custom finder to search by Meter Number
    Optional<CustomerBill> findByMeterNumber(String meterNumber);
}