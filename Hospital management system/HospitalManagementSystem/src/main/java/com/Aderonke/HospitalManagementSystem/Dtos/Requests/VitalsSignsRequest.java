package com.Aderonke.HospitalManagementSystem.Dtos.Requests;


import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.UUID;


@Setter
@Getter
public class VitalsSignsRequest {

    private Double temperature;
    private String bloodPressure;
    private Double weight;
    private Double heartRate;
    private LocalDateTime recordedAt;
    private UUID patientId;
    private UUID nurseId;
}

