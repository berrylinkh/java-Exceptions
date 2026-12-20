package com.Aderonke.HospitalManagementSystem.Utils;

import com.Aderonke.HospitalManagementSystem.Data.Models.Appointment;
import com.Aderonke.HospitalManagementSystem.Dtos.Requests.AppointmentRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.AppointmentResponse;

import java.time.format.DateTimeFormatter;

public class AppointmentMapper {

    public static Appointment mapToAppointment(AppointmentRequest request) {

        Appointment appointment = new Appointment();

        appointment.setReason(request.getReason());
        appointment.setDateTime(request.getDateTime());
        appointment.setAppointmentStatus("BOOKED");

        return appointment;
    }

    public static AppointmentResponse mapToAppointmentResponse(Appointment appointment) {

        AppointmentResponse response = new AppointmentResponse();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a");

        response.setAppointmentId(appointment.getAppointmentId());
        response.setPatientName(appointment.getPatient().getFullName());
        response.setDoctorName(appointment.getDoctor().getEmployeeFullName());
        response.setReason(appointment.getReason());
        response.setAppointmentDateTime(appointment.getDateTime().format(formatter));
        response.setAppointmentStatus(appointment.getAppointmentStatus());

        return response;
    }

}
