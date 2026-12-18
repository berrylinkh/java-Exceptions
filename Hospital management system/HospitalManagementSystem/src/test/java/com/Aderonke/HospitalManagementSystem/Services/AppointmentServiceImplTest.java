package com.Aderonke.HospitalManagementSystem.Services;

import com.Aderonke.HospitalManagementSystem.Data.Models.Doctor;
import com.Aderonke.HospitalManagementSystem.Data.Models.Patient;
import com.Aderonke.HospitalManagementSystem.Data.Models.User;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.DoctorRepository;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.PatientRepository;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.UserRepository;
import com.Aderonke.HospitalManagementSystem.Dtos.Requests.AppointmentRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.AppointmentResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;


@SpringBootTest
@Transactional
public class AppointmentServiceImplTest {

    @Autowired
    private AppointmentService appointmentService;
    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    DoctorRepository doctorRepository;
    @Autowired
    private UserRepository userRepository;

    @Test
    public void testBookAppointment() {

        Patient patient = new Patient();
        patient.setFullName("Aderonke Alowonle");
        patient.setGender("Female");
        patient.setAddress("ilupeju");
        patient.setPhoneNumber("08023456789");

        Patient savedPatient = patientRepository.save(patient);

        User user = new User();
        user.setUsername("taiwopaul");
        user.setPassword("hashpassword");
        user.setActive(true);

        User savedUser = userRepository.save(user);

        Doctor doctor = new Doctor();
        doctor.setEmployeeFullName("Taiwo Paul");
        doctor.setPhoneNumber("08034456789");
        doctor.setUser(savedUser);

        Doctor savedDoctor = doctorRepository.save(doctor);

        AppointmentRequest request = new AppointmentRequest();
        request.setPatientId(savedPatient.getPatientId());
        request.setDoctorId(savedDoctor.getStaffId());
        request.setReason("medical check");

        LocalDateTime appointmentDateTime = LocalDateTime.of(2027, 4, 12, 8, 0);
        request.setDateTime(appointmentDateTime);

        AppointmentResponse response = appointmentService.bookAppointment(request);

        assertEquals("Aderonke Alowonle", response.getPatientName());
        assertEquals("Taiwo Paul", response.getDoctorName());
        assertEquals("medical check", response.getReason());
        assertEquals("12-04-2027 08:00 AM", response.getAppointmentDateTime());
    }
}
