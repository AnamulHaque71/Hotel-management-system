package com.example.hms.controller;

import com.example.hms.entity.Room;
import com.example.hms.service.RoomService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/rooms")
public class RoomController {
    private final RoomService service;

    @GetMapping
    @Transactional
    public String list(Model model){
        model.addAttribute("rooms", service.all());
        return "rooms/list";
    }

    @GetMapping("/new")
    public String createForm(Model model){
        model.addAttribute("room", new Room());
        return "rooms/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("room") Room r, BindingResult br){
        if (br.hasErrors()) return "rooms/form";
        r.setCurrentOccupancy(r.getCurrentOccupancy()==0?0:r.getCurrentOccupancy());
        service.save(r);
        return "redirect:/rooms";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model){
        model.addAttribute("room", service.get(id));
        return "rooms/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("room") Room r, BindingResult br){
        if (br.hasErrors()) return "rooms/form";
        r.setId(id);
        service.save(r);
        return "redirect:/rooms";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "redirect:/rooms";
    }
}