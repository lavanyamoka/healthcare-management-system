package com.hms.patient;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public PatientResponse addPatient(@Valid @RequestBody PatientRequest request){
         return patientService.create(request);
    }

    @GetMapping
    public List<PatientResponse> getPatients(){
        return patientService.getAll();
    }

    @GetMapping("/{id}")
    public PatientResponse patientByID(@PathVariable Long id){
        return patientService.getByID(id);
    }

    @PutMapping("/{id}")
    public PatientResponse updatePatient(@PathVariable Long id,@Valid @RequestBody PatientRequest patient){
        return patientService.update(id, patient);
    }

    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Long id){
        patientService.deleteByID(id);
    }
}
