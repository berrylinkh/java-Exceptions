package com.Aderonke.HospitalManagementSystem.Data.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Setter
@Getter
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID prescriptionId;

    @Column(nullable = false)
    private String dosage;
    @Column(nullable = false)
    private Integer durationDays;

    @Column(nullable = false)
    private LocalDate issuedDate;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @ManyToMany
    private List<Drug> drugs;
}
