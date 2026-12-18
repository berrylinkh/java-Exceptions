package com.Aderonke.HospitalManagementSystem.Data.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table (name = "nurses")
@Setter
@Getter
public class Nurse extends Staff {
    private String ward;

}
