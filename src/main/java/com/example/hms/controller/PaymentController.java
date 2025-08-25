package com.example.hms.controller;

import com.example.hms.entity.Payment;
import com.example.hms.repository.StudentRepository;
import com.example.hms.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/payments")
public class PaymentController {
    private final PaymentService service;
    private final StudentRepository studentRepo;

    @GetMapping
    public String list(Model model){
        model.addAttribute("payments", service.all());
        return "payments/list";
    }

    @GetMapping("/new")
    public String createForm(Model model){
        model.addAttribute("payment", new Payment());
        model.addAttribute("students", studentRepo.findAll());
        return "payments/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("payment") Payment p, BindingResult br, Model model){
        if (br.hasErrors()) {
            model.addAttribute("students", studentRepo.findAll());
            return "payments/form";
        }
        service.save(p);
        return "redirect:/payments";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "redirect:/payments";
    }
}