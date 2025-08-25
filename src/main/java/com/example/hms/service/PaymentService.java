package com.example.hms.service;

import com.example.hms.entity.Payment;
import com.example.hms.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository repo;
    public List<Payment> all(){ return repo.findAll(); }
    public Payment save(Payment p){ return repo.save(p); }
    public void delete(Long id){ repo.deleteById(id); }
    public List<Payment> between(LocalDate from, LocalDate to){ return repo.findByPaidOnBetween(from, to); }
}