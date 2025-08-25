package com.example.hms.controller;

import com.example.hms.entity.Student;
import com.example.hms.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;

    @GetMapping()
    @Transactional
    public String list(Model model){
        model.addAttribute("students", service.all());
        return "students/list";
    }

    @GetMapping("/new")
    public String createForm(Model model){
        model.addAttribute("student", new Student());
        return "students/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("student") Student s, BindingResult br){
        if (br.hasErrors()) return "students/form";
        service.save(s);
        return "redirect:/students";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model){
        model.addAttribute("student", service.get(id));
        return "students/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("student") Student s, BindingResult br){
        if (br.hasErrors()) return "students/form";
        s.setId(id);
        service.save(s);
        return "redirect:/students";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "redirect:/students";
    }
}