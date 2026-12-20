package com.Aderonke.HospitalManagementSystem.Services;

import com.Aderonke.HospitalManagementSystem.Dtos.Requests.VitalsSignsRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.VitalsSignsResponse;

public interface VitalsSignsService {

    VitalsSignsResponse setVitalsSigns (VitalsSignsRequest request);
}
