package org.example.hospital_management_system.Service;


import org.example.hospital_management_system.Models.Patient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.sql.SQLOutput;
import java.util.List;

@Service
public class PatientService {
    private static final Logger logger = LoggerFactory,getLogger(PatientService.class);

    public List<Patient> getAllPatients(){
        try{
            System.out.println("Into Service Layer");
            return null;
        }catch(Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occured while {}",e.getMessage());
            return null;

    }

}
