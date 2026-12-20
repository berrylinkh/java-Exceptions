package com.Aderonke.HospitalManagementSystem.Services;


import com.Aderonke.HospitalManagementSystem.Dtos.Requests.AppointmentRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.AppointmentResponse;

import java.util.UUID;

public interface AppointmentService {

    AppointmentResponse bookAppointment(AppointmentRequest request);
    AppointmentResponse updateAppointment(UUID appointmentId, AppointmentRequest request);
}
