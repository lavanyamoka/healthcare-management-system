package com.hms.patient;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PatientResponse {

    private Long id;
    private String name;
    private Integer age;
    private String email;
    private String phoneNumber;

}
