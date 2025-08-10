package com.demo.service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "doctor_details")
public class DoctorEntity {
    @Column(name = "id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name ="doctor_name")
    private String name;

    @Column(name = "specialization")
    private String specialization;

    @Column(name ="experience_years")
    private  int experience;

    @OneToMany(mappedBy = "doctorInfo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PatientEntity> patients = new ArrayList<>();



}

