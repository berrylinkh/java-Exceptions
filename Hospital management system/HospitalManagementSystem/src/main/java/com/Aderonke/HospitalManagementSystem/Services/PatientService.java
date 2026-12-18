package com.Aderonke.HospitalManagementSystem.Services;

import com.Aderonke.HospitalManagementSystem.Data.Models.Patient;
import com.Aderonke.HospitalManagementSystem.Dtos.Requests.RegisterPatientRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.FindPatientResponse;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.RegisterPatientResponse;

import java.util.List;
import java.util.UUID;


public interface PatientService  {

        RegisterPatientResponse registerPatient(RegisterPatientRequest request);

        FindPatientResponse findPatientById(UUID patientId);

        List <FindPatientResponse> findAllPatients();

        FindPatientResponse updatePatient(UUID patientId, RegisterPatientRequest request);

        void deletePatient(UUID patientId);

}
