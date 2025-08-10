package com.demo.patient.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Patient {
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Long patientId;
    private String patientName;
    private Date lastConsultationDate;
    private Date nextConsultationDate;
    private String consultingDoctorName;
}
