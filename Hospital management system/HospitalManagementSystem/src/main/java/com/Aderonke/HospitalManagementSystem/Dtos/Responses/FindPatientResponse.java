package com.Aderonke.HospitalManagementSystem.Dtos.Responses;

import com.Aderonke.HospitalManagementSystem.Data.Models.Prescription;
import com.Aderonke.HospitalManagementSystem.Data.Models.VitalsSigns;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;
@Setter
@Getter
public class FindPatientResponse {

    private UUID patientId;

    private String fullName;

    private String gender;

    private String address;

    private String phoneNumber;

    private List<Prescription> prescriptions;

    private List<VitalsSigns> vitalsSigns;
}


