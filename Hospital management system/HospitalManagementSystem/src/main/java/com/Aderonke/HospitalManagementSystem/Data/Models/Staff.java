package com.Aderonke.HospitalManagementSystem.Data.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table( name = "staff")
@Setter
@Getter
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID staffId;

    private String employeeFullName;
    private String phoneNumber;

    @OneToOne(fetch= FetchType.LAZY)
    @JoinColumn(name = "user_id", unique = true, nullable = false)
    private User user;

}
