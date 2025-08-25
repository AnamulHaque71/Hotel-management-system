package com.example.hms.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Student student;

    @NotNull @Positive
    private Double amount;

    @NotNull
    private LocalDate paidOn;

    private String method; // Cash, bKash, Card, etc.
    private String remarks;
}