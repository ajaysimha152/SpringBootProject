package com.demo.service.services;

import com.demo.service.entity.DoctorEntity;
import com.demo.service.model.Doctor;
import com.demo.service.repo.DoctorRepository;
import com.demo.service.repo.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DoctorServiceImpl implements DoctorService{

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private PatientRepository patientRepository;

    //Method to save doctor details
    @Override
    public Doctor saveDoctorDetails(Doctor doctor){
        DoctorEntity doctorEntity=new DoctorEntity();
        doctorEntity.setExperience(doctor.getExperience());
        doctorEntity.setSpecialization(doctor.getSpecialization());
        doctorEntity.setName(doctor.getName());
        doctorRepository.save(doctorEntity);
        return doctor;
    }

    @Override
    public Doctor getDoctorById(Long id){
        Optional<DoctorEntity> entity =doctorRepository.findById(id);

        if(entity.isPresent()){
            DoctorEntity doctorEntity=entity.get();
            return Doctor.builder().id(doctorEntity.getId())
                    .specialization(doctorEntity.getSpecialization())
                    .experience(doctorEntity.getExperience())
                    .name(doctorEntity.getName()).build();
        }
        else{
            throw new RuntimeException("Doctor not found for id ="+id);
        }
    }

    //Methods to list all doctors by name
    @Override
    public List<Doctor>  getDoctorDetails(String name){
        List<DoctorEntity> doctorEntity=doctorRepository.findByName(name);
        List<Doctor> doctors=new ArrayList<>();
        for(DoctorEntity entity:doctorEntity){
            Doctor doctor= Doctor.builder().id(entity.getId())
                    .name(entity.getName())
                    .experience(entity.getExperience())
                    .specialization(entity.getSpecialization())
                    .build();
            doctors.add(doctor);
        }

        //new way of setting model attributes
        //return Doctor.builder().experience(doctorEntity.getExperience())
               // .name(doctorEntity.getName())
               // .specialization(doctorEntity.getSpecialization())
                //.build();
        //doctor.setExperience(doctorEntity.getExperience());
        //doctor.setName(doctorEntity.getName());
        //doctor.setSpecialization(doctorEntity.getSpecialization());
        //return doctor;
        return doctors;

    }

    //Method to list all doctors
    @Override
    public List<Doctor> getDoctorsList(){
        List<DoctorEntity> doctorEntities=doctorRepository.findAll();
        List<Doctor> doctors=new ArrayList<>() ;
            for(DoctorEntity entity:doctorEntities){
                Doctor doctor=new Doctor();
                doctor.setId(entity.getId());
                doctor.setName(entity.getName());
                doctor.setExperience(entity.getExperience());
                doctor.setSpecialization(entity.getSpecialization());
                doctors.add(doctor);

            }
        return doctors;
    }

    //Method to update details if id present else to add new entity
    @Override
    public Doctor updateDoctorDetails(Doctor doctor){
        if(doctor.getId() != null){
            Optional<DoctorEntity> entity=doctorRepository.findById(doctor.getId());
            if(entity.isPresent()){
                DoctorEntity doctorEntity=entity.get();
                doctorEntity.setName(doctor.getName());
                doctorEntity.setExperience(doctor.getExperience());
                doctorEntity.setSpecialization(doctor.getSpecialization());
                doctorRepository.save(doctorEntity);
                return doctor;
            }
            else{
                throw new RuntimeException("Doctor not found for "+doctor.getId());
            }

        }
        else{
            saveDoctorDetails(doctor);

        }
        return doctor;

    }

    @Override
    public void deleteDoctorById(Long id) {
        Optional<DoctorEntity> entity=doctorRepository.findById(id);
        if(entity.isPresent()){
            DoctorEntity doctorEntity=entity.get();
            doctorRepository.deleteById(id);
        }
        else{
            throw new RuntimeException();
        }

    }

}
