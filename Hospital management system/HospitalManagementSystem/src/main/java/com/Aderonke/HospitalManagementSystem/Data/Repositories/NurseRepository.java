package com.Aderonke.HospitalManagementSystem.Data.Repositories;

import com.Aderonke.HospitalManagementSystem.Data.Models.Nurse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface NurseRepository extends JpaRepository<Nurse, UUID> {
}
