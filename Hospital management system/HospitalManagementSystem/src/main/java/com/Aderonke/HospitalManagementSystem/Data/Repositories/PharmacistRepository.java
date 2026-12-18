package com.Aderonke.HospitalManagementSystem.Data.Repositories;

import com.Aderonke.HospitalManagementSystem.Data.Models.Pharmacist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PharmacistRepository extends JpaRepository<Pharmacist, UUID> {
}
