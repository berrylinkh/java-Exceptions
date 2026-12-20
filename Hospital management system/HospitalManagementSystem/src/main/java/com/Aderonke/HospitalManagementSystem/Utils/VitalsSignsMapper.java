package com.Aderonke.HospitalManagementSystem.Utils;

import com.Aderonke.HospitalManagementSystem.Data.Models.VitalsSigns;
import com.Aderonke.HospitalManagementSystem.Dtos.Requests.VitalsSignsRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.VitalsSignsResponse;

public class VitalsSignsMapper {

    public static VitalsSigns mapToRequest(VitalsSignsRequest request) {

        VitalsSigns vitalsSigns = new VitalsSigns();

        vitalsSigns.setTemperature(request.getTemperature());
        vitalsSigns.setBloodPressure(request.getBloodPressure());
        vitalsSigns.setWeight(request.getWeight());
        vitalsSigns.setHeartRate(request.getHeartRate());
        vitalsSigns.setRecordedAt(request.getRecordedAt());

        return vitalsSigns;
    }

    public static VitalsSignsResponse mapToVitalsSignsResponse(VitalsSigns vitalsSigns) {

        VitalsSignsResponse response = new VitalsSignsResponse();

        response.setVitalSignId(vitalsSigns.getVitalId());
        response.setTemperature(vitalsSigns.getTemperature());
        response.setBloodPressure(vitalsSigns.getBloodPressure());
        response.setWeight(vitalsSigns.getWeight());
        response.setHeartRate(vitalsSigns.getHeartRate());
        response.setRecordedAt(vitalsSigns.getRecordedAt());

        response.setPatientId(vitalsSigns.getPatient().getPatientId());
        response.setNurseId(vitalsSigns.getNurse().getStaffId());

        return response;
    }
}
