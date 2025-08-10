package com.demo.service.services;

import com.demo.service.model.Doctor;

import java.util.List;

public interface DoctorService {
    public Doctor saveDoctorDetails(Doctor doctor);
    public List<Doctor> getDoctorDetails(String name);
    public Doctor getDoctorById(Long id);
    public List<Doctor> getDoctorsList();
    public Doctor updateDoctorDetails(Doctor doctor);

    public void deleteDoctorById(Long id);
}
