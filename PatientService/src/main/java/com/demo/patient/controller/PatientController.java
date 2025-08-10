package com.demo.patient.controller;

import com.demo.patient.exception.PatientNotExistsException;
import com.demo.patient.model.Doctor;
import com.demo.patient.model.Patient;
import com.demo.patient.model.PatientDetails;
import com.demo.patient.model.PatientDoctorDetails;
import com.demo.patient.services.PatientService;
import com.demo.patient.services.PatientServiceImp;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "tag_at_class_level", description = "Patients related class level tag")
public class PatientController {

    @Autowired
    public PatientService patientService;


    @GetMapping(value = "/patientDetailsByName/{name}")
    public List<PatientDoctorDetails> showPatientDetailsByName(@PathVariable String name ){
        List<PatientDoctorDetails> patientDoctorDetails=patientService.showPatientDetails(name);

        if(CollectionUtils.isEmpty(patientDoctorDetails)){
            throw new PatientNotExistsException("Patient not Found in Data Base");
       }
        return patientDoctorDetails;

    }


    @Tag(name = "create")
    @Tag(name = "common_tag_at_method_level")
    @Tag(name = "create patients")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true)
    @PostMapping(value = "/savePatient")
    public PatientDoctorDetails savePatient(@RequestBody PatientDoctorDetails patientDoctorDetails){
        patientService.savePatient(patientDoctorDetails);
        return patientDoctorDetails;
    }

    @GetMapping(value = "/getDoctorDetails/{name}")
    public List<Doctor> getDoctorDetails(@PathVariable String name){
        return patientService.getDoctorDetails(name);
    }

    @GetMapping(value = "/getDoctorsPatientDetails/{id}")
    public PatientDetails getPatientsOfDoctor(@PathVariable Long id){
        return patientService.getDoctorsPatientDetails(id);
    }

    @PostMapping(value = "/saveDoctor")
    public Doctor SaveDoctor(@RequestBody Doctor doctor){
        return patientService.saveDoctor(doctor);
    }
}
