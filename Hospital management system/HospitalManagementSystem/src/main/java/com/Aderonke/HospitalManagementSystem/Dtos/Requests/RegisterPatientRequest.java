package com.Aderonke.HospitalManagementSystem.Dtos.Requests;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RegisterPatientRequest {


    private String fullName;

    private String gender;

    private String address;

    private String phoneNumber;
}
