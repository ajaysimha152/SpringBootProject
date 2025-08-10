package com.demo.patient.repository;
import com.demo.patient.entity.DoctorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorRepository extends JpaRepository<DoctorEntity,Long> {

        List<DoctorEntity> findByName(String name);
//    List<DoctorEntity> findAll();
//    Optional<DoctorEntity> findById(Integer id);
//    void deleteById(Integer id);
}
