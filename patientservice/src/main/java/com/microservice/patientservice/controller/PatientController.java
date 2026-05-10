package com.microservice.patientservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.microservice.patientservice.dto.ResponsePatientDTO;
import com.microservice.patientservice.services.PatientService;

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

}
