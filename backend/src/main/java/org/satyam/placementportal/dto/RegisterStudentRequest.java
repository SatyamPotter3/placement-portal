package org.satyam.placementportal.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterStudentRequest {
    @NotBlank
    @Email
    private String email;
    @NotBlank
    @Size(min = 6, message = "must be at least 6 characters")
    private String password;
    @NotBlank
    private String name;
    @NotBlank
    private String rollNo;
    @NotBlank
    private String branch;
    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("10.0")
    private Double cgpa;
    @Min(0)
    private Integer backlogs = 0;
    private String phone;
    private Integer graduationYear;
}