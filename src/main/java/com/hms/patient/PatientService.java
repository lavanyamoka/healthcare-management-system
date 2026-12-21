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

    public PatientResponse create(PatientRequest request) {
        Patient patient = new Patient();
        patient.setName(request.getName());
        patient.setAge(request.getAge());
        patient.setEmail(request.getEmail());
        patient.setPhoneNumber(request.getPhoneNumber());

        Patient saved = patientRepository.save(patient);
        return toResponse(saved);
    }

    private Patient findPatient(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(id));
    }

    private PatientResponse toResponse(Patient patient) {
        PatientResponse response = new PatientResponse();

        response.setId(patient.getId());
        response.setName(patient.getName());
        response.setAge(patient.getAge());
        response.setEmail(patient.getEmail());
        response.setPhoneNumber(patient.getPhoneNumber());
        return response;
    }

    public List<PatientResponse> getAll(){
        return patientRepository.findAll().stream()
                .map(this::toResponse).toList();
    }

    public PatientResponse getByID(Long id){
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(id));

        return toResponse(patient);
    }

    public PatientResponse update(Long id, PatientRequest patient) {
        Patient existing = findPatient(id);          // has the id
        existing.setName(patient.getName());
        existing.setAge(patient.getAge());
        existing.setEmail(patient.getEmail());
        existing.setPhoneNumber(patient.getPhoneNumber());
        Patient patient1 = patientRepository.save(existing); // id exists → UPDATE
        return toResponse(patient1);
    }

    public void deleteByID(Long id){
        patientRepository.deleteById(id);
    }
}
