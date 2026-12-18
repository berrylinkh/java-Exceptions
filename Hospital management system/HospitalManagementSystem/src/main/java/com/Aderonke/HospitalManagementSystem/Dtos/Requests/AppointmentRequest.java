package com.Aderonke.HospitalManagementSystem.Dtos.Requests;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
public class AppointmentRequest {
    private UUID patientId;
    private UUID doctorId;;
    private String reason;
    private LocalDateTime dateTime;
}
