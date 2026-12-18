package com.Aderonke.HospitalManagementSystem.Data.Models;

import jakarta.persistence.Entity;

@Entity
public class Pharmacist extends Staff {

    private String licenseNumber;
}
