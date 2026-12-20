package com.Aderonke.HospitalManagementSystem.Dtos.Responses;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;


@Setter
@Getter
public class AppointmentResponse {

    private UUID appointmentId;
    private String patientName;
    private String doctorName ;
    private String reason;
    private String appointmentDateTime;
    private String appointmentStatus;


}
