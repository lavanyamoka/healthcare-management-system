package com.hms.patient;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public Patient addPatient(@RequestBody Patient patient){
         return patientService.create(patient);
    }

    @GetMapping
    public List<Patient> getPatients(){
        return patientService.getAll();
    }

    @GetMapping("/{id}")
    public Patient patientByID(@PathVariable Long id){
        return patientService.getByID(id);
    }

    @PutMapping("/{id}")
    public Patient updatePatient(@PathVariable Long id, @RequestBody Patient patient){
        return patientService.update(id, patient);
    }

    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Long id){
        patientService.deleteByID(id);
    }
}
