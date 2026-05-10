package com.microservice.patientservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.microservice.patientservice.dto.RequestPatientDTO;
import com.microservice.patientservice.dto.ResponsePatientDTO;
import com.microservice.patientservice.services.PatientService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/patients")
public class PatientController {

    private PatientService patientService;

    PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping("/getAllPatients")
    public ResponseEntity<List<ResponsePatientDTO>> getAllPatients() {
        List<ResponsePatientDTO> patients = patientService.getAllPatients();
        return ResponseEntity.ok().body(patients);
    }

    @PostMapping("/addPatient")
    public ResponseEntity<ResponsePatientDTO> addPatient(@Valid @RequestBody RequestPatientDTO requestPatientDTO) {
        ResponsePatientDTO patient = patientService.addPatient(requestPatientDTO);
        return ResponseEntity.ok().body(patient);
    }

}
