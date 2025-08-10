package com.demo.service.repo;

import com.demo.service.entity.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<PatientEntity,Long> {
    List<PatientEntity> findByName(String name);

}
