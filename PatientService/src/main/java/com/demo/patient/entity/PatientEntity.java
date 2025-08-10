package com.demo.patient.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "patient_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PatientEntity {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long patientId;

    @Column(name = "patient_name")
    private String name;

    @Column(name = "last_consultation_date")
    private Date lastConsultationDate;

    @Column(name = "next_consultation_date")
    private Date nextConsultationDate;

    @Column(name = "consulting_doctor_name")
    private String consultingDoctorName;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private DoctorEntity doctorInfo;
}
