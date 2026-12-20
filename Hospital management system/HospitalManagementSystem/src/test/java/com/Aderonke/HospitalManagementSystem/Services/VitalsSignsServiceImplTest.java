package com.Aderonke.HospitalManagementSystem.Services;


import com.Aderonke.HospitalManagementSystem.Data.Models.Patient;
import com.Aderonke.HospitalManagementSystem.Data.Models.User;
import com.Aderonke.HospitalManagementSystem.Data.Models.Nurse;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.PatientRepository;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.UserRepository;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.NurseRepository;
import com.Aderonke.HospitalManagementSystem.Dtos.Requests.VitalsSignsRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.VitalsSignsResponse;
import com.Aderonke.HospitalManagementSystem.Exceptions.PatientException;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;

    @SpringBootTest
    @Transactional
    public class VitalsSignsServiceImplTest {

        @Autowired
        private VitalsSignsService vitalsSignsService;

        @Autowired
        private PatientRepository patientRepository;

        @Autowired
        private NurseRepository nurseRepository;

        @Autowired
        private UserRepository userRepository;


        @Test
        public void testThatVitalsSignsCanBeRecorded() {

            Patient patient = new Patient();
            patient.setFullName("Aderonke Alowonle");
            patient.setGender("Female");
            patient.setAddress("ilupeju");
            patient.setPhoneNumber("08023456789");
            Patient savedPatient = patientRepository.save(patient);

            User user = new User();
            user.setUsername("nurse01");
            user.setPassword("password");
            user.setActive(true);
            User savedUser = userRepository.save(user);

            Nurse nurse = new Nurse();
            nurse.setEmployeeFullName("Mary Johnson");
            nurse.setPhoneNumber("08034456789");
            nurse.setUser(savedUser);
            Nurse savedNurse = nurseRepository.save(nurse);

            VitalsSignsRequest request = new VitalsSignsRequest();
            request.setTemperature(36.5);
            request.setBloodPressure("120/80");
            request.setWeight(65.0);
            request.setHeartRate(74.05);
            request.setRecordedAt(LocalDateTime.of(2027, 4, 12, 9, 30));
            request.setPatientId(savedPatient.getPatientId());
            request.setNurseId(savedNurse.getStaffId());
            VitalsSignsResponse response = vitalsSignsService.setVitalsSigns(request);

            assertNotNull(response.getVitalSignId());
            assertEquals(36.5, response.getTemperature());
            assertEquals("120/80", response.getBloodPressure());
            assertEquals(65.0, response.getWeight());
            assertEquals(74.05, response.getHeartRate());
            assertEquals(LocalDateTime.of(2027, 4, 12, 9, 30),response.getRecordedAt());
            assertEquals(savedPatient.getPatientId(), response.getPatientId());
            assertEquals(savedNurse.getStaffId(), response.getNurseId());
        }


        @Test
        public void testThatExceptionIsThrownWhenPatientDoesNotExist() {

            VitalsSignsRequest request = new VitalsSignsRequest();

            request.setTemperature(36.5);
            request.setBloodPressure("120/80");
            request.setWeight(65.0);
            request.setHeartRate(74.05);
            request.setRecordedAt(LocalDateTime.of(2027, 4, 12, 9, 30));

            request.setPatientId(UUID.randomUUID());

            assertThrows(PatientException.class, () -> vitalsSignsService.setVitalsSigns(request));
        }
    }
