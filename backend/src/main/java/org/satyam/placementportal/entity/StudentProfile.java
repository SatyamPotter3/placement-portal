package org.satyam.placementportal.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name = "student_profiles")
@Getter
@Setter
@NoArgsConstructor
public class StudentProfile extends BaseEntity {
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;
    @Column(nullable = false)
    private String name;
    @Column(unique = true)
    private String rollNo;
    private String branch;
    private Double cgpa;
    private Integer backlogs = 0;
    private String phone;
    @Column(length = 1000)
    private String skills;
    private String resumePath;
    private Integer graduationYear;
}