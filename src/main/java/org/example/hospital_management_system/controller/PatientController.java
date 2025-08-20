package org.example.hospital_management_system.controller;


import org.example.hospital_management_system.Models.Patient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/patients")
public class PatientController {
    @GetMapping
    private List<Patient> getAllPatient() {
        System.out.println("Fetching all patients");
        return null;
    }
}
