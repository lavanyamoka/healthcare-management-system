package com.hms.patient;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient create(Patient patient){
        return patientRepository.save(patient);
    }

    public List<Patient> getAll(){
        return patientRepository.findAll();
    }

    public Patient getByID(Long id){
        return patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(id));
    }

    public Patient update(Long id, Patient patient) {
        Patient existing = getByID(id);          // has the id
        existing.setName(patient.getName());
        existing.setAge(patient.getAge());
        existing.setEmail(patient.getEmail());
        existing.setPhoneNumber(patient.getPhoneNumber());
        return patientRepository.save(existing); // id exists → UPDATE
    }

    public void deleteByID(Long id){
        patientRepository.deleteById(id);
    }
}
