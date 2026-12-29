package com.hms.doctor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class DoctorNotFoundException extends RuntimeException{

    public DoctorNotFoundException(Long id){
        super("Doctor not found with the id"+ id);
    }

}
