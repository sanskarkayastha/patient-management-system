package com.microservice.patientservice.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.microservice.patientservice.dto.RequestPatientDTO;
import com.microservice.patientservice.dto.ResponsePatientDTO;
import com.microservice.patientservice.mapper.PatientRequestDTOMapper;
import com.microservice.patientservice.model.Patient;
import com.microservice.patientservice.repository.PatientRepository;

@Service
public class PatientService {

    private PatientRepository patientRepository;

    PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<ResponsePatientDTO> getAllPatients() {

        List<Patient> patients = patientRepository.findAll();

        List<ResponsePatientDTO> response = patients.stream()
                .map(patient -> PatientRequestDTOMapper.mapResponsePatientDTO(patient)).toList();
        return response;
    }

    public ResponsePatientDTO addPatient(RequestPatientDTO requestPatientDTO) {
        Patient patient = PatientRequestDTOMapper.mapToPatient(requestPatientDTO);
        patientRepository.save(patient);

        return PatientRequestDTOMapper.mapResponsePatientDTO(patient);
    }
}
