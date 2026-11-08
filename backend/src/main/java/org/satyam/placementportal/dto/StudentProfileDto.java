package org.satyam.placementportal.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class StudentProfileDto {
    private Long id;
    private String email;
    private String name;
    private String rollNo;
    private String branch;
    private Double cgpa;
    private Integer backlogs;
    private String phone;
    private String skills;
    private String resumePath;
    private Integer graduationYear;
}
