package com.Aderonke.HospitalManagementSystem.Dtos.Responses;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class RegisterPatientResponse {

    private String fullName;
    private String phoneNumber;
    private UUID patientId;
}
