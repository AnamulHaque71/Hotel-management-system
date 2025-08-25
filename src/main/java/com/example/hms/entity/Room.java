package com.example.hms.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(unique = true)
    private String roomNumber;

    @Min(1)
    private int capacity;

    @Min(0)
    private int currentOccupancy;

    private String type; // e.g., Single, Double, Dorm
    private Double monthlyFee;
}