package com.Aderonke.HospitalManagementSystem.Data.Repositories;

import com.Aderonke.HospitalManagementSystem.Data.Models.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ReceptionistRepository extends JpaRepository<Patient, UUID> {
}
