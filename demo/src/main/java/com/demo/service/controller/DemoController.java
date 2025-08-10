package com.demo.service.controller;
//import com.demo.service.model.Doctor;
import com.demo.service.model.Doctor;
        import com.demo.service.services.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@Controller
@RestController
public class DemoController {
    @Autowired
    private DoctorService doctorService;
    //@RequestMapping(value = "/getData",method= RequestMethod.GET,produces={"application/xml"},consumes= MediaType.APPLICATION_XML_VALUE)

    @GetMapping(value ="/getData/{name}")
    public List<Doctor> getData(@PathVariable String name){

        return doctorService.getDoctorDetails(name);

    }

    @GetMapping(value = "/getDoctorById/{id}")
    public Doctor getDoctorDetails(@PathVariable Long id){
        return doctorService.getDoctorById(id);

    }

    @PostMapping(value = "/saveDoctorDetails")
    public Doctor saveDoctor(@RequestBody Doctor doctor){

        return doctorService.saveDoctorDetails(doctor);
    }


    @GetMapping(value="/doctorsList")
    public List<Doctor> listDoctors(){
        return doctorService.getDoctorsList();
    }


    @PutMapping(value = "/updateDoctorDetails")
    public Doctor updateDoctorDetails(@RequestBody Doctor doctor){
        return doctorService.updateDoctorDetails(doctor);
    }

    @DeleteMapping(value = "/deleteDoctor/{id}")
    public String deleteDoctor(@PathVariable Long id){
        doctorService.deleteDoctorById(id);
        return "Doctor with id "+id+" is deleted successfully";
    }

}
