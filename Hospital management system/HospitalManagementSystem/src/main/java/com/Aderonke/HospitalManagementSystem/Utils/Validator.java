package com.Aderonke.HospitalManagementSystem.Utils;

import com.Aderonke.HospitalManagementSystem.Dtos.Requests.RegisterPatientRequest;
import com.Aderonke.HospitalManagementSystem.Exceptions.PatientException;

public class Validator {

        public static void isNull(String value, String message) {
            if (value == null || value.isBlank()) {
                throw new PatientException(message);
            }
        }

        public static void validate(RegisterPatientRequest request) {

            if (request == null) {
                throw new PatientException("Patient details cannot be null");
            }

            isNull(request.getFullName(), "Patient name cannot be empty or null");
            isNull(request.getGender(), "Patient gender cannot be empty or null");
            isNull(request.getAddress(), "Patient address cannot be empty or null");
            isNull(request.getPhoneNumber(), "Patient phone number cannot be empty or null");
        }
    }
