package com.microservice.patientservice.mapper;

import com.microservice.patientservice.dto.ResponsePatientDTO;
import com.microservice.patientservice.model.Patient;

public class PatientRequestDTOMapper {

    public static ResponsePatientDTO mapResponsePatientDTO(Patient patient) {
        ResponsePatientDTO responsePatientDTO = new ResponsePatientDTO();

        responsePatientDTO.setId(patient.getId().toString());
        responsePatientDTO.setEmail(patient.getEmail());
        responsePatientDTO.setName(patient.getName());
        responsePatientDTO.setDateOfBirth(patient.getDateOfBirth().toString());
        responsePatientDTO.setRegisteredDate(patient.getRegisteredDate().toString());

        return responsePatientDTO;
    }
}
