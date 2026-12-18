package com.Aderonke.HospitalManagementSystem.Data.Repositories;

import com.Aderonke.HospitalManagementSystem.Data.Models.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {
}
