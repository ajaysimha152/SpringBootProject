package com.demo.patient.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientDetails {
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Long doctorId;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String doctorName;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String doctorSpecialization;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private  Integer doctorExperience;

    private List<Patient> patientsUnderDoctor;
//    @JsonInclude(JsonInclude.Include.NON_NULL)
//    private Long patientId;
//    private String patientName;
//    private Date lastConsultationDate;
//    private Date nextConsultationDate;
//    private String consultingDoctorName;
}
