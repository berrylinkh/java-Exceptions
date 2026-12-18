package com.Aderonke.HospitalManagementSystem.Utils;

import com.Aderonke.HospitalManagementSystem.Data.Models.Patient;
import com.Aderonke.HospitalManagementSystem.Dtos.Requests.RegisterPatientRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.FindPatientResponse;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.RegisterPatientResponse;


public class PatientMapper {

    public static Patient mapToPatient(RegisterPatientRequest request) {

        Patient patient = new Patient();

        patient.setFullName(request.getFullName());
        patient.setGender(request.getGender());
        patient.setAddress(request.getAddress());
        patient.setPhoneNumber(request.getPhoneNumber());

        return patient;
    }

    public static RegisterPatientResponse mapRegistered(Patient patient) {

        RegisterPatientResponse response = new RegisterPatientResponse();

        response.setFullName(patient.getFullName());
        response.setPhoneNumber(patient.getPhoneNumber());
        response.setPatientId(patient.getPatientId());

        return response;
    }
    public static FindPatientResponse map(Patient patient) {

        FindPatientResponse response = new FindPatientResponse();

        response.setPatientId(patient.getPatientId());
        response.setFullName(patient.getFullName());
        response.setAddress(patient.getAddress());
        response.setGender(patient.getGender());
        response.setPhoneNumber(patient.getPhoneNumber());
        response.setPrescriptions(patient.getPrescriptions());
        response.setVitalsSigns(patient.getVitalSigns());

        return response;
    }
}

