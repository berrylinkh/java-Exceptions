
package com.Aderonke.HospitalManagementSystem.Services;

import com.Aderonke.HospitalManagementSystem.Data.Models.Patient;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.PatientRepository;
import com.Aderonke.HospitalManagementSystem.Dtos.Requests.RegisterPatientRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.FindPatientResponse;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.RegisterPatientResponse;
import com.Aderonke.HospitalManagementSystem.Exceptions.PatientException;
import com.Aderonke.HospitalManagementSystem.Utils.PatientMapper;

import com.Aderonke.HospitalManagementSystem.Utils.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static com.Aderonke.HospitalManagementSystem.Utils.Validator.validate;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepository patientRepository;


    @Override
    public RegisterPatientResponse registerPatient(RegisterPatientRequest request){

        validate(request);
        Patient newPatient = PatientMapper.mapToPatient(request);

        Patient patient = patientRepository.save(newPatient);

        return PatientMapper.mapRegistered(patient);
    }

    @Override
    public FindPatientResponse findPatientById(UUID patientId)
            throws PatientException {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new PatientException("Patient not found"));

        return PatientMapper.map(patient);
    }

    @Override
    public List<FindPatientResponse> findAllPatients() {

        List<Patient> patients = patientRepository.findAll();

        List<FindPatientResponse> patientResponses = new ArrayList<>();

        for (Patient patient : patients) {
            patientResponses.add(PatientMapper.map(patient));
        }

        return patientResponses;
    }

    @Override
    public FindPatientResponse updatePatient(UUID patientId, RegisterPatientRequest request)
            throws PatientException {

        validate(request);

        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new PatientException("Patient not found"));

        patient.setFullName(request.getFullName());
        patient.setGender(request.getGender());
        patient.setAddress(request.getAddress());
        patient.setPhoneNumber(request.getPhoneNumber());

        Patient updatedPatient = patientRepository.save(patient);

        return PatientMapper.map(updatedPatient);
    }

    @Override
    public void deletePatient(UUID patientId) throws PatientException {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new PatientException("Patient not found"));

        patientRepository.delete(patient);
    }
}
