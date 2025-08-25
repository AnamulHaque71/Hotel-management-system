package com.example.hms.controller;

import com.example.hms.entity.Allocation;
import com.example.hms.repository.RoomRepository;
import com.example.hms.repository.StudentRepository;
import com.example.hms.service.AllocationService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/allocations")
public class AllocationController {
    private final AllocationService service;
    private final StudentRepository studentRepo;
    private final RoomRepository roomRepo;

    @GetMapping
    @Transactional
    public String list(Model model){
        model.addAttribute("allocations", service.all());
        return "allocations/list";
    }

    @GetMapping("/new")
    public String createForm(Model model){
        model.addAttribute("allocation", new Allocation());
        model.addAttribute("students", studentRepo.findAll());
        model.addAttribute("rooms", roomRepo.findAll());
        return "allocations/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("allocation") Allocation a, BindingResult br, Model model){
        if (br.hasErrors()) {
            model.addAttribute("students", studentRepo.findAll());
            model.addAttribute("rooms", roomRepo.findAll());
            return "allocations/form";
        }
        try {
            service.allocate(a);
        } catch (IllegalStateException ex){
            br.rejectValue(null, "error", ex.getMessage());
            model.addAttribute("students", studentRepo.findAll());
            model.addAttribute("rooms", roomRepo.findAll());
            return "allocations/form";
        }
        return "redirect:/allocations";
    }

    @PostMapping("/{id}/checkout")
    public String checkout(@PathVariable Long id){
        service.checkout(id);
        return "redirect:/allocations";
    }
}