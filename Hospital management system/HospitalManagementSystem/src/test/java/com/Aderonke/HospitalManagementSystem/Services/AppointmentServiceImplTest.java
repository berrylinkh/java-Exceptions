package com.Aderonke.HospitalManagementSystem.Services;

import com.Aderonke.HospitalManagementSystem.Data.Models.Appointment;
import com.Aderonke.HospitalManagementSystem.Data.Models.Doctor;
import com.Aderonke.HospitalManagementSystem.Data.Models.Patient;
import com.Aderonke.HospitalManagementSystem.Data.Models.User;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.AppointmentRepository;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.DoctorRepository;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.PatientRepository;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.UserRepository;
import com.Aderonke.HospitalManagementSystem.Dtos.Requests.AppointmentRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.AppointmentResponse;
import com.Aderonke.HospitalManagementSystem.Exceptions.AppointmentException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Transactional
public class AppointmentServiceImplTest {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;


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
        user.setPassword("password");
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
        assertEquals("BOOKED", response.getAppointmentStatus());
    }


    @Test
    public void testUpdateAppointment() {

        Patient patient = new Patient();
        patient.setFullName("Aderonke Alowonle");
        patient.setGender("Female");
        patient.setAddress("ilupeju");
        patient.setPhoneNumber("08023456789");

        Patient savedPatient = patientRepository.save(patient);


        User user = new User();
        user.setUsername("taiwopaul");
        user.setPassword("password");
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
        request.setDateTime(LocalDateTime.of(2027, 4, 12, 8, 0));
        AppointmentResponse bookedAppointment = appointmentService.bookAppointment(request);

        AppointmentRequest updateRequest = new AppointmentRequest();
        updateRequest.setPatientId(savedPatient.getPatientId());
        updateRequest.setDoctorId(savedDoctor.getStaffId());
        updateRequest.setReason("general body checkup");
        updateRequest.setDateTime(LocalDateTime.of(2027, 4, 15, 10, 30));
        AppointmentResponse response = appointmentService.updateAppointment(bookedAppointment.getAppointmentId(), updateRequest);

        assertEquals(bookedAppointment.getAppointmentId(), response.getAppointmentId());
        assertEquals("Aderonke Alowonle", response.getPatientName());
        assertEquals("Taiwo Paul", response.getDoctorName());
        assertEquals("general body checkup", response.getReason());
        assertEquals("15-04-2027 10:30 AM", response.getAppointmentDateTime());
        assertEquals("BOOKED", response.getAppointmentStatus());
    }


    @Test
    public void testThatExceptionIsThrownWhenAppointmentDoesNotExist() {

        UUID appointmentId = UUID.randomUUID();

        AppointmentRequest request = new AppointmentRequest();
        request.setReason("general checkup");
        request.setDateTime(LocalDateTime.of(2027, 4, 15, 10, 30));

        assertThrows(AppointmentException.class, () -> appointmentService.updateAppointment(appointmentId, request));
    }
}