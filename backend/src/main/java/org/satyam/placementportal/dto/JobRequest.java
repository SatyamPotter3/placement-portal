package org.satyam.placementportal.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.satyam.placementportal.enums.JobType;

import java.time.LocalDate;

@Getter
@Setter
public class JobRequest {
    @NotBlank
private String title;
    @Size(max=4000)
    private String description;
    private String location;
    @NotNull
    private JobType jobType;
    @DecimalMin("0.0")
    private Double packageLpa;
    @DecimalMin("0.0")
    @DecimalMax("10.0")
    private Double minCgpa;
    @Min(0)
    private Integer maxBacklogs;
    private String allowedBranches; //eg. CSE,IT,ECE
    @FutureOrPresent
    private LocalDate deadline;
}
