package com.Aderonke.HospitalManagementSystem.Data.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table (name ="doctors")
@Setter
@Getter
public class Doctor extends Staff {

    private String specialty;
    private String licenseNumber;
}
