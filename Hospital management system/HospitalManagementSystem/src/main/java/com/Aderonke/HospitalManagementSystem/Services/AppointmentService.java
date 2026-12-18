package com.Aderonke.HospitalManagementSystem.Services;


import com.Aderonke.HospitalManagementSystem.Dtos.Requests.AppointmentRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.AppointmentResponse;

public interface AppointmentService {

    AppointmentResponse bookAppointment(AppointmentRequest request);
}
