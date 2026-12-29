package com.hms.doctor;

import com.hms.patient.PatientService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @PostMapping
    public DoctorResponse addDoctor(@Valid @RequestBody DoctorRequest doctor){
        return doctorService.create(doctor);
    }

    @GetMapping
    public List<DoctorResponse> getDoctors(){
        return doctorService.getAll();
    }

    @GetMapping("/{id}")
    public DoctorResponse doctorByID(@PathVariable Long id){
        return doctorService.getByID(id);
    }

    @PutMapping("/{id}")
    public DoctorResponse updateDoctor(@PathVariable Long id, @Valid @RequestBody DoctorRequest request){
        return doctorService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable Long id){
        doctorService.deleteByID(id);
    }






}
