package com.Aderonke.HospitalManagementSystem.Dtos.Responses;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
public class VitalsSignsResponse {

    private UUID vitalSignId;
    private Double temperature;
    private String bloodPressure;
    private Double weight;
    private Double heartRate;
    private LocalDateTime recordedAt;
    private UUID patientId;
    private UUID nurseId;
}
