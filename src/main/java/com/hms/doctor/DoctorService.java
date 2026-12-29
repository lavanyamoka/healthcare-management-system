package com.hms.doctor;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public DoctorResponse create(DoctorRequest request){
        Doctor doctor = new Doctor();
        doctor.setName(request.getName());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setPhoneNumber(request.getPhoneNumber());
        doctor.setEmail(request.getEmail());

        Doctor saved = doctorRepository.save(doctor);

        return toResponse(saved);
    }

    private DoctorResponse toResponse(Doctor doctor) {
        DoctorResponse response = new DoctorResponse();

        response.setId(doctor.getId());
        response.setName(doctor.getName());
        response.setEmail(doctor.getEmail());
        response.setPhoneNumber(doctor.getPhoneNumber());
        return response;

    }

    public List<DoctorResponse> getAll(){
        return doctorRepository.findAll().stream()
                .map(this::toResponse).toList();
    }

    public Doctor findByID(Long id){
        return doctorRepository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException(id));
    }

    public DoctorResponse getByID(Long id){
        return toResponse(findByID(id));
    }

    public DoctorResponse update(Long id, DoctorRequest doctor){

        Doctor existing = findByID(id);
        existing.setName(doctor.getName());
        existing.setSpecialization(doctor.getSpecialization());
        existing.setEmail(doctor.getEmail());
        existing.setPhoneNumber(doctor.getPhoneNumber());
        Doctor saved = doctorRepository.save(existing);
        return toResponse(saved);
    }

    public void deleteByID(Long id) {
        Doctor doctor = findByID(id);
        doctorRepository.delete(doctor);
    }



}
