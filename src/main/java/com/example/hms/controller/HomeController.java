package com.example.hms.controller;

import com.example.hms.repository.AllocationRepository;
import com.example.hms.repository.PaymentRepository;
import com.example.hms.repository.RoomRepository;
import com.example.hms.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final StudentRepository studentRepo;
    private final RoomRepository roomRepo;
    private final AllocationRepository allocationRepo;
    private final PaymentRepository paymentRepo;

    @GetMapping("/")
    public String dashboard(Model model){
        model.addAttribute("studentCount", studentRepo.count());
        model.addAttribute("roomCount", roomRepo.count());
        model.addAttribute("activeAllocations", allocationRepo.findAll().stream().filter(a->a.getEndDate()==null).count());
        var start = LocalDate.now().withDayOfMonth(1);
        var end = start.plusMonths(1).minusDays(1);
        double total = paymentRepo.findByPaidOnBetween(start,end).stream().mapToDouble(p->p.getAmount()).sum();
        model.addAttribute("monthlyRevenue", total);
        return "dashboard";
    }
}
