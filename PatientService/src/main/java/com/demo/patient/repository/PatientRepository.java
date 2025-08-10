package com.demo.patient.repository;

import com.demo.patient.entity.DoctorEntity;
import com.demo.patient.entity.PatientEntity;
import com.demo.patient.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<PatientEntity,Long> {
    List<PatientEntity> findByName(String name);
    List<PatientEntity> findByDoctorInfo_Id(Long doctorId);

}
