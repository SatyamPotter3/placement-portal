package org.satyam.placementportal.service;

import org.satyam.placementportal.dto.UpdateStudentProfileRequest;
import org.satyam.placementportal.entity.StudentProfile;
import org.satyam.placementportal.exception.ResourceNotFoundException;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.satyam.placementportal.dto.StudentProfileDto;
import org.satyam.placementportal.repository.StudentProfileRepository;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentProfileRepository studentProfileRepository;

    @Transactional(readOnly = true)
    public StudentProfileDto getProfile(String email) {

        return toDto(findByEmail(email));
    }
    @Transactional
    public StudentProfileDto updateProfile(String email, UpdateStudentProfileRequest req){
        StudentProfile profile= findByEmail(email);
        profile.setName(req.getName());
        profile.setBranch(req.getBranch());
        profile.setCgpa(req.getCgpa());
        profile.setBacklogs(req.getBacklogs());
        profile.setPhone(req.getPhone());
        profile.setSkills(req.getSkills());
        profile.setGraduationYear(req.getGraduationYear());
        return toDto(studentProfileRepository.save(profile));
    }
    public StudentProfile findByEmail(String email) {
        return studentProfileRepository.findByUserEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Student profile not found"));
    }
    private StudentProfileDto toDto(StudentProfile p) {
        return StudentProfileDto.builder()
                .id(p.getId())
                .email(p.getUser().getEmail())
                .name(p.getName())
                .rollNo(p.getRollNo())
                .branch(p.getBranch())
                .cgpa(p.getCgpa())
                .backlogs(p.getBacklogs())
                .phone(p.getPhone())
                .skills(p.getSkills())
                .resumePath(p.getResumePath())
                .graduationYear(p.getGraduationYear())
                .build();
    }

}
