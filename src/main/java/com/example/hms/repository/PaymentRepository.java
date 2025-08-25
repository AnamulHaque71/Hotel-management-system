package com.example.hms.repository;

import com.example.hms.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByPaidOnBetween(LocalDate from, LocalDate to);
}