package com.Aderonke.HospitalManagementSystem.Data.Repositories;

import com.Aderonke.HospitalManagementSystem.Data.Models.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PrescriptionRepository extends JpaRepository<Prescription, UUID> {
}
