package com.demo.patient.services;

import com.demo.patient.model.Doctor;
import com.demo.patient.model.Patient;
import com.demo.patient.model.PatientDetails;
import com.demo.patient.model.PatientDoctorDetails;

import java.util.List;

public interface PatientService {

    public List<PatientDoctorDetails> showPatientDetails(String name);

    public PatientDoctorDetails savePatient(PatientDoctorDetails patientDoctorDetails);

    public List<Doctor> getDoctorDetails(String name);


    PatientDetails getDoctorsPatientDetails(Long id);

    Doctor saveDoctor(Doctor doctor);
}
