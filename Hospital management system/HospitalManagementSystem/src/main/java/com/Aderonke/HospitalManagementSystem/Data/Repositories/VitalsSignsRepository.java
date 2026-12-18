package com.Aderonke.HospitalManagementSystem.Data.Repositories;

import com.Aderonke.HospitalManagementSystem.Data.Models.VitalsSigns;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface VitalsSignsRepository extends JpaRepository<VitalsSigns, UUID> {
}
