package com.Aderonke.HospitalManagementSystem.Controllers;

import com.Aderonke.HospitalManagementSystem.Dtos.Requests.VitalsSignsRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.VitalsSignsResponse;
import com.Aderonke.HospitalManagementSystem.Services.VitalsSignsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

public class VitalsSignsController {

    @RestController
    @RequestMapping("/vital-signs")
    public class VitalSignsController {

        @Autowired
        private VitalsSignsService vitalsSignsService;

        @PostMapping("/record-vitals")
        public ResponseEntity<VitalsSignsResponse> setVitalsSigns(@RequestBody VitalsSignsRequest request) {

            VitalsSignsResponse response = vitalsSignsService.setVitalsSigns(request);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }
    }

}
