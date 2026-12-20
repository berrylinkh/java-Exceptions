package com.Aderonke.HospitalManagementSystem.Controllers;

import com.Aderonke.HospitalManagementSystem.Services.AppointmentService;
import com.Aderonke.HospitalManagementSystem.Dtos.Requests.AppointmentRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.AppointmentResponse;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping("/book-appointment")
    public ResponseEntity<AppointmentResponse> bookAppointment(@RequestBody AppointmentRequest request) {

        AppointmentResponse response = appointmentService.bookAppointment(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/update-appointment/{appointmentId}")
    public ResponseEntity<AppointmentResponse> updateAppointment(@PathVariable UUID appointmentId,@RequestBody AppointmentRequest request) {

        AppointmentResponse response = appointmentService.updateAppointment(appointmentId, request);

        return ResponseEntity.ok(response);
    }
}

