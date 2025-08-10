package com.demo.patient.services;

import com.demo.patient.entity.DoctorEntity;
import com.demo.patient.entity.PatientEntity;
import com.demo.patient.exception.PatientNotExistsException;
import com.demo.patient.model.Doctor;
import com.demo.patient.model.Patient;
import com.demo.patient.model.PatientDetails;
import com.demo.patient.model.PatientDoctorDetails;
import com.demo.patient.repository.DoctorRepository;
import com.demo.patient.repository.PatientRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.client.RestTemplate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;


@Service
@Slf4j
public class PatientServiceImp implements PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${doctor.service.url}")
    private String doctorServiceUrl;


    @Override
    public List<PatientDoctorDetails> showPatientDetails(String name){
        List<PatientEntity> patientEntities = patientRepository.findByName(name);
//        if(CollectionUtils.isEmpty(patientEntities)){
//            throw new PatientNotExistsException("Patient not Found in Data Base");
//        }
        List<PatientDoctorDetails> patients = new ArrayList<>();
        for (PatientEntity entity : patientEntities) {
            Patient patient = new Patient();
            Doctor doctor = new Doctor();
            PatientDoctorDetails patientDoctorDetails = new PatientDoctorDetails();
            patient.setPatientId(entity.getPatientId());
            patient.setPatientName((entity.getName()));
            patient.setLastConsultationDate(entity.getLastConsultationDate());
            patient.setConsultingDoctorName(entity.getConsultingDoctorName());
            patient.setLastConsultationDate(entity.getLastConsultationDate());
            patientDoctorDetails.setPatientDetails(patient);
            if (entity.getDoctorInfo() != null) {
                doctor.setId(entity.getDoctorInfo().getId());
                doctor.setName(entity.getDoctorInfo().getName());
                doctor.setSpecialization(entity.getDoctorInfo().getSpecialization());
                doctor.setExperience(entity.getDoctorInfo().getExperience());
                patientDoctorDetails.setDoctorDetails(doctor);
            }
            patients.add(patientDoctorDetails);
        }
        return patients;
    }

    @Override
    public PatientDoctorDetails savePatient(PatientDoctorDetails patientDoctorDetails){
        PatientEntity patientEntity=new PatientEntity();
        patientEntity.setPatientId(patientDoctorDetails.getPatientDetails().getPatientId());
        patientEntity.setName(patientDoctorDetails.getPatientDetails().getPatientName());
        patientEntity.setConsultingDoctorName(patientDoctorDetails.getPatientDetails().getConsultingDoctorName());
        patientEntity.setNextConsultationDate(patientDoctorDetails.getPatientDetails().getNextConsultationDate());
        patientEntity.setLastConsultationDate(patientDoctorDetails.getPatientDetails().getLastConsultationDate());
        getDoctorDetails(patientDoctorDetails, patientEntity);
        patientRepository.save(patientEntity);
        return patientDoctorDetails;
    }

    @Async("CustomThreadExecutor")
    private void getDoctorDetails(PatientDoctorDetails patientDoctorDetails, PatientEntity patientEntity) {
        Optional<DoctorEntity> dBdoctorEntity=doctorRepository.findById(patientDoctorDetails.getDoctorDetails().getId());
        dBdoctorEntity.ifPresent(patientEntity::setDoctorInfo);
    }

    @Override
    public List<Doctor> getDoctorDetails(String name) {
        String url=doctorServiceUrl+"/getData"+"/"+name;
        log.info("url to get doctor details "+url);
        ParameterizedTypeReference<List<Doctor>> response=new ParameterizedTypeReference<List<Doctor>>(){

        };
        try {
            ResponseEntity<List<Doctor>> doctorResponse = restTemplate.exchange(url, HttpMethod.GET, null, response);
            if (doctorResponse.getStatusCode().is2xxSuccessful()) {
                return doctorResponse.getBody();
            }
        }catch (Exception exception){
            log.error("Failed to get Doctor Details",exception);
        }
        return List.of();
    }

    @Override
    public PatientDetails getDoctorsPatientDetails(Long id) {
        PatientDetails doctorPatientDetails=new PatientDetails();
        Optional<DoctorEntity> entity=doctorRepository.findById(id);
        if(entity.isPresent()){
             DoctorEntity doctorEntity=entity.get();
             PatientDetails patientDetails=new PatientDetails();
             patientDetails.setDoctorId(doctorEntity.getId());
             patientDetails.setDoctorExperience(doctorEntity.getExperience());
             patientDetails.setDoctorName(doctorEntity.getName());
             patientDetails.setDoctorSpecialization(doctorEntity.getSpecialization());
             //doctorPatientDetails.setDoctorDetails(doctor);
             //Optional<PatientEntity> patientEntity=patientRepository.findById((long) Math.toIntExact(doctorEntity.getPatientId()));
             //if(patientEntity.isPresent()){
                 //PatientEntity patient=patientEntity.get();
                 List<PatientEntity> patientEntities=patientRepository.findByDoctorInfo_Id(id);
            List<Patient> patients = new ArrayList<>();
            for (PatientEntity patientEntity : patientEntities) {
                Patient patient = new Patient();
                patient.setPatientId(patientEntity.getPatientId());
                patient.setPatientName(patientEntity.getName());
                patient.setConsultingDoctorName(patientEntity.getConsultingDoctorName());
                patient.setLastConsultationDate(patientEntity.getLastConsultationDate());
                patient.setNextConsultationDate(patientEntity.getNextConsultationDate());
                patients.add(patient);
            }

//                 modelPatient.setPatientName(patient.getName());
//                 modelPatient.setPatientId(patient.getPatientId());
//                 modelPatient.setConsultingDoctorName(patient.getConsultingDoctorName());
//                 modelPatient.setLastConsultationDate(patient.getLastConsultationDate());
//                 modelPatient.setNextConsultationDate(patient.getNextConsultationDate());
                 patientDetails.setPatientsUnderDoctor(patients);
            return patientDetails;
             //}
       }
        return null;
    }

    @Override
    public Doctor saveDoctor(Doctor doctor) {
        String url=doctorServiceUrl+"/saveDoctorDetails";
        log.info("Url to save doctor from patient "+url);
        ParameterizedTypeReference<Doctor> reference=new ParameterizedTypeReference<Doctor>() {
        };
        try{
            HttpEntity<Doctor> doctorHttpEntity=new HttpEntity<>(doctor);
            ResponseEntity<Doctor> doctorResponseEntity=restTemplate.exchange(url,HttpMethod.POST,doctorHttpEntity,reference);
            if(doctorResponseEntity.getStatusCode().is2xxSuccessful()){
                return doctorResponseEntity.getBody();
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return null;

    }
}

