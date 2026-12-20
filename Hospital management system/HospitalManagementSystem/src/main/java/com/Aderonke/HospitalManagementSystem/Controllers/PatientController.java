package com.Aderonke.HospitalManagementSystem.Controllers;


import com.Aderonke.HospitalManagementSystem.Dtos.Requests.RegisterPatientRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.FindPatientResponse;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.RegisterPatientResponse;
import com.Aderonke.HospitalManagementSystem.Services.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/create-patient")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @PostMapping("/create-patient")
    public ResponseEntity<RegisterPatientResponse> registerPatient(@RequestBody RegisterPatientRequest request) {

        RegisterPatientResponse response = patientService.registerPatient(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/get-patient-by-id/{patientId}")
    public ResponseEntity<FindPatientResponse> findPatientById(@PathVariable UUID patientId) {

        FindPatientResponse response = patientService.findPatientById(patientId);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @GetMapping("/get-all-patients")
    public ResponseEntity<List<FindPatientResponse>> findAllPatients(){
        List <FindPatientResponse> response = patientService.findAllPatients();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/update-patient/{patientId}")
    public ResponseEntity<FindPatientResponse> updatePatient(@PathVariable UUID patietId, RegisterPatientRequest request){
        FindPatientResponse response = patientService.updatePatient(patietId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete-patient/{patientId}")
    public ResponseEntity<Void> deletePatient(@PathVariable UUID patientId) {

        patientService.deletePatient(patientId);

        return ResponseEntity.noContent().build();
    }
}