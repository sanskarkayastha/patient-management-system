package com.microservice.patientservice.mapper;

import java.time.LocalDate;

import com.microservice.patientservice.dto.RequestPatientDTO;
import com.microservice.patientservice.dto.ResponsePatientDTO;
import com.microservice.patientservice.model.Patient;

public class PatientRequestDTOMapper {

    public static ResponsePatientDTO mapResponsePatientDTO(Patient patient) {
        ResponsePatientDTO responsePatientDTO = new ResponsePatientDTO();

        responsePatientDTO.setId(patient.getId().toString());
        responsePatientDTO.setEmail(patient.getEmail());
        responsePatientDTO.setName(patient.getName());
        responsePatientDTO.setAddress(patient.getAddress());
        responsePatientDTO.setDateOfBirth(patient.getDateOfBirth().toString());
        responsePatientDTO.setRegisteredDate(patient.getRegisteredDate().toString());

        return responsePatientDTO;
    }

    public static Patient mapToPatient(RequestPatientDTO requestPatientDTO) {
        Patient patient = new Patient();
        patient.setEmail(requestPatientDTO.getEmail());
        patient.setName(requestPatientDTO.getName());
        patient.setAddress(requestPatientDTO.getAddress());
        patient.setDateOfBirth(LocalDate.parse(requestPatientDTO.getDateOfBirth()));
        patient.setRegisteredDate(LocalDate.now());

        return patient;
    }
}
