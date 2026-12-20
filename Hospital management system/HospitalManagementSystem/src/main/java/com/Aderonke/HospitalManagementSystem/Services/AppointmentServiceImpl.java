package com.Aderonke.HospitalManagementSystem.Services;

import com.Aderonke.HospitalManagementSystem.Data.Models.Appointment;
import com.Aderonke.HospitalManagementSystem.Data.Models.Doctor;
import com.Aderonke.HospitalManagementSystem.Data.Models.Patient;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.AppointmentRepository;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.DoctorRepository;
import com.Aderonke.HospitalManagementSystem.Data.Repositories.PatientRepository;
import com.Aderonke.HospitalManagementSystem.Dtos.Requests.AppointmentRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.AppointmentResponse;
import com.Aderonke.HospitalManagementSystem.Exceptions.AppointmentException;
import com.Aderonke.HospitalManagementSystem.Exceptions.DoctorException;
import com.Aderonke.HospitalManagementSystem.Exceptions.PatientException;
import com.Aderonke.HospitalManagementSystem.Utils.AppointmentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AppointmentServiceImpl implements AppointmentService{

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Override
    public AppointmentResponse bookAppointment(AppointmentRequest request) {

          Doctor doctor = doctorRepository.findById(request.getDoctorId()).orElseThrow(() -> new DoctorException("Doctor not found"));
          Patient patient = patientRepository.findById(request.getPatientId()).orElseThrow(() -> new PatientException("Patient not found"));

          Appointment appointment = AppointmentMapper.mapToAppointment(request);

          appointment.setDoctor(doctor);
          appointment.setPatient(patient);

          Appointment saveAppointment = appointmentRepository.save(appointment);

          return AppointmentMapper.mapToAppointmentResponse(saveAppointment);
    }

    @Override
    public AppointmentResponse updateAppointment(UUID appointmentId, AppointmentRequest request) {

        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow(() -> new AppointmentException("Appointment not found"));

        Doctor doctor = doctorRepository.findById(request.getDoctorId()).orElseThrow(() -> new DoctorException("Doctor not found"));

        Patient patient = patientRepository.findById(request.getPatientId()).orElseThrow(() -> new PatientException("Patient not found"));

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setDateTime(request.getDateTime());
        appointment.setReason(request.getReason());

        Appointment updatedAppointment = appointmentRepository.save(appointment);

        return AppointmentMapper.mapToAppointmentResponse(updatedAppointment);
    }
}
