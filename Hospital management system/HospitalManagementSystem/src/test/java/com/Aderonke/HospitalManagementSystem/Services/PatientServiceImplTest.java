package com.Aderonke.HospitalManagementSystem.Services;

import com.Aderonke.HospitalManagementSystem.Data.Repositories.PatientRepository;
import com.Aderonke.HospitalManagementSystem.Dtos.Requests.RegisterPatientRequest;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.FindPatientResponse;
import com.Aderonke.HospitalManagementSystem.Dtos.Responses.RegisterPatientResponse;
import com.Aderonke.HospitalManagementSystem.Exceptions.PatientException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class PatientServiceImplTest {

    @Autowired
    private PatientService patientService;
    @Autowired
    private PatientRepository patientRepository;


    @Test
    public void testThatPatientCanBeRegistered(){

    RegisterPatientRequest request = new RegisterPatientRequest();
    request.setFullName("Anchor Alloy");
    request.setGender("male");
    request.setAddress("sabo");
    request.setPhoneNumber("09023456789");

    RegisterPatientResponse response = patientService.registerPatient(request);
    assertNotNull(response.getPatientId());
    assertEquals("Anchor Alloy",response.getFullName());
    assertEquals("09023456789", response.getPhoneNumber());

}

    @Test
    public void testExceptionForNullOrEmptyRegisteredPatientName(){

        RegisterPatientRequest request = new RegisterPatientRequest();
        request.setFullName("");
        request.setGender("male");
        request.setAddress("sabo");
        request.setPhoneNumber("09023456789");
        assertThrows(PatientException.class,()-> patientService.registerPatient(request));

    }
    @Test
    public void testExceptionForNullOrEmptyRegisteredPatientAddress(){

        RegisterPatientRequest request = new RegisterPatientRequest();
        request.setFullName("Anchor Alloy");
        request.setGender("male");
        request.setAddress(null);
        request.setPhoneNumber("09023456789");
        assertThrows(PatientException.class,()-> patientService.registerPatient(request));

    }

    @Test
    public void testExceptionForNullOrEmptyRegisteredPatientGender(){

        RegisterPatientRequest request = new RegisterPatientRequest();
        request.setFullName("Anchor Alloy");
        request.setGender(null);
        request.setAddress("sabo");
        request.setPhoneNumber("09023456789");

      assertThrows(PatientException.class,()-> patientService.registerPatient(request));
    }
    @Test
    public void testExceptionForNullOrEmptyRegisteredPatientPhoneNumber(){

        RegisterPatientRequest request = new RegisterPatientRequest();
        request.setFullName("Anchor Alloy");
        request.setGender("male");
        request.setAddress("sabo");
        request.setPhoneNumber(null);
        assertThrows(PatientException.class,()-> patientService.registerPatient(request));
    }


    @Test
    public void testThatFindPatientById() {
        RegisterPatientRequest request = new RegisterPatientRequest();
        request.setFullName("Anchor Alloy");
        request.setGender("male");
        request.setAddress("sabo");
        request.setPhoneNumber("09023456789");

        RegisterPatientResponse registeredPatient = patientService.registerPatient(request);

        FindPatientResponse response = patientService.findPatientById(registeredPatient.getPatientId());

        assertNotNull(response);
        assertNotNull(response.getPatientId());
        assertEquals("Anchor Alloy", response.getFullName());
        assertEquals("male", response.getGender());
        assertEquals("sabo", response.getAddress());
        assertEquals("09023456789", response.getPhoneNumber());

    }
    @Test
    public void testThatPatientCanBeUpdated() {
        RegisterPatientRequest request = new RegisterPatientRequest();
        request.setFullName("Anchor Alloy");
        request.setGender("male");
        request.setAddress("sabo");
        request.setPhoneNumber("09023456789");

        RegisterPatientResponse registeredPatient = patientService.registerPatient(request);

        RegisterPatientRequest updateRequest = new RegisterPatientRequest();
        updateRequest.setFullName("Anchor Alloy Updated");
        updateRequest.setGender("male");
        updateRequest.setAddress("Ibadan");
        updateRequest.setPhoneNumber("08012345678");

        FindPatientResponse updateResponse = patientService.updatePatient(registeredPatient.getPatientId(), updateRequest);

        assertNotNull(updateResponse);
        assertEquals(registeredPatient.getPatientId(), updateResponse.getPatientId());
        assertEquals("Anchor Alloy Updated", updateResponse.getFullName());
        assertEquals("male", updateResponse.getGender());
        assertEquals("Ibadan", updateResponse.getAddress());
        assertEquals("08012345678", updateResponse.getPhoneNumber());
    }

    @Test
    public void testThatPatientCanBeDeleted() {
        RegisterPatientRequest request = new RegisterPatientRequest();
        request.setFullName("Anchor Alloy");
        request.setGender("male");
        request.setAddress("sabo");
        request.setPhoneNumber("09023456789");

        RegisterPatientResponse registeredPatient = patientService.registerPatient(request);

        patientService.deletePatient(registeredPatient.getPatientId());

        assertFalse(patientRepository.existsById(registeredPatient.getPatientId()));
    }
}