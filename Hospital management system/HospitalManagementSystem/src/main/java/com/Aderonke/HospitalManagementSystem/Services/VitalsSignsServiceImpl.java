package com.Aderonke.HospitalManagementSystem.Services;

import com.Aderonke.HospitalManagementSystem.Data.Models.Nurse;
import com.Aderonke.HospitalManagementSystem.Data.Models.Patient;
import com.Aderonke.HospitalManagementSystem.Data.Models.VitalsSigns;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.NurseRepository;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.PatientRepository;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.VitalsSignsRepository;
import com.Aderonke.HospitalManagementSystem.Dtos.Requests.VitalsSignsRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.VitalsSignsResponse;
import com.Aderonke.HospitalManagementSystem.Exceptions.NurseException;
import com.Aderonke.HospitalManagementSystem.Exceptions.PatientException;
import com.Aderonke.HospitalManagementSystem.Utils.VitalsSignsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class VitalsSignsServiceImpl implements VitalsSignsService {


    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private NurseRepository nurseRepository;

    @Autowired
    VitalsSignsRepository vitalsSignsRepository;


    @Override
    public VitalsSignsResponse setVitalsSigns(VitalsSignsRequest request) {

        Patient patient = patientRepository.findById(request.getPatientId()).orElseThrow(() -> new PatientException("Patient not found"));

        Nurse nurse = nurseRepository.findById(request.getNurseId()).orElseThrow(() -> new NurseException("Nurse not found"));

        VitalsSigns vitalsSigns = VitalsSignsMapper.mapToRequest(request);

        vitalsSigns.setPatient(patient);
        vitalsSigns.setNurse(nurse);

        VitalsSigns savedVitalsSigns = vitalsSignsRepository.save(vitalsSigns);

        return VitalsSignsMapper.mapToVitalsSignsResponse(savedVitalsSigns);
    }

}
