package org.satyam.placementportal.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateStudentProfileRequest {
    @NotBlank
    private String name;
    @NotBlank
    private String branch;
    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("10.0")
    private Double cgpa;
    @NotNull
    @Min(0)
    private Integer backlogs;
    private String phone;
    @Size(max = 1000)
    private String skills;
    private Integer graduationYear;

}
