package com.Aderonke.HospitalManagementSystem.Data.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Setter
@Getter
public class VitalsSigns {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID vitalId;

    @Column(nullable = false)
    private Double temperature;

    @Column(nullable = false)
    private String bloodPressure;

    private Double weight;

    private double heartRate;

    private LocalDateTime recordedAt;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "nurse_id")
    private Nurse nurse;

}