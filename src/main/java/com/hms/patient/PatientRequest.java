package com.hms.patient;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PatientRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Age is required")
    @Min(value = 0, message = "Age cannot be negative")
    private Integer age;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email")
    private String email;

    @NotBlank(message = "Phone Number is required")
    @Pattern(regexp = "^(\\+91)?[6-9]\\d{9}$",
            message = "Enter a valid Indian mobile number")
    private String phoneNumber;



}
