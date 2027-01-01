package org.satyam.placementportal.service;

import lombok.RequiredArgsConstructor;
import org.satyam.placementportal.dto.ApplicationResponse;
import org.satyam.placementportal.dto.EligibilityResult;
import org.satyam.placementportal.dto.PagedResponse;
import org.satyam.placementportal.dto.StatusUpdateRequest;
import org.satyam.placementportal.entity.Application;
import org.satyam.placementportal.entity.Company;
import org.satyam.placementportal.entity.JobPosting;
import org.satyam.placementportal.entity.StudentProfile;
import org.satyam.placementportal.enums.ApplicationStatus;
import org.satyam.placementportal.exception.BadRequestException;
import org.satyam.placementportal.exception.DuplicateResourceException;
import org.satyam.placementportal.exception.ResourceNotFoundException;
import org.satyam.placementportal.repository.ApplicationRepository;
import org.satyam.placementportal.repository.JobPostingRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final JobPostingRepository jobPostingRepository;
    private final StudentService studentService;
    private final CompanyService companyService;
    private final EligibilityService eligibilityService;

    //student
    @Transactional(readOnly = true)
    public EligibilityResult checkEligibility(String studentEmail, Long jobId) {
        StudentProfile studentProfile = studentService.findByEmail(studentEmail);
        return eligibilityService.check(studentProfile, findJob(jobId));
    }

    @Transactional
    public ApplicationResponse apply(String studentEmail, Long jobId) {
        StudentProfile studentProfile = studentService.findByEmail(studentEmail);
        JobPosting job = findJob(jobId);
        if (applicationRepository.existsByStudentIdAndJobId(studentProfile.getId(), job.getId())) {
            throw new DuplicateResourceException("You have already applied to this job!!");
        }
        EligibilityResult result = eligibilityService.check(studentProfile, job);
        if (!result.eligible()) {
            throw new BadRequestException("Not eligible: " + String.join("; ", result.reasons()));
        }
        Application application = new Application();
        application.setStudent(studentProfile);
        application.setJob(job);
        application.setStatus(ApplicationStatus.APPLIED);
        return toResponse(applicationRepository.save(application));
    }

    @Transactional(readOnly = true)
    public List<ApplicationResponse> myApplications(String studentEmail) {
        StudentProfile student = studentService.findByEmail(studentEmail);
        return applicationRepository.findByStudentIdOrderByCreatedAtDesc(student.getId())
                .stream().map(this::toResponse).toList();
    }

    //company
    @Transactional(readOnly = true)
    public List<ApplicationResponse> applicantsForJob(String companyEmail, Long jobId) {
        Company company = companyService.findByEmail(companyEmail);
        JobPosting job = jobPostingRepository.findByIdAndCompanyId(jobId, company.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));
        return applicationRepository.findByJobIdOrderByCreatedAtDesc(job.getId())
                .stream().map(this::toResponse).toList();
    }

    @Transactional
    public ApplicationResponse updateStatus(String companyEmail, Long applicationId, StatusUpdateRequest req) {
        Company company = companyService.findByEmail(companyEmail);
        Application application = applicationRepository
                .findByIdAndJobCompanyId(applicationId, company.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
        ApplicationStatus from = application.getStatus();
        ApplicationStatus to = req.getStatus();
        if (!isAllowed(from, to)) {
            throw new BadRequestException("Cannot change status from " + from + " to " + to);
        }
        application.setStatus(to);
        if (req.getRemarks() != null) {
            application.setRemarks(req.getRemarks());
        }
        return toResponse(applicationRepository.save(application));
    }
    //helpers
    private JobPosting findJob(Long jobId) {
        return jobPostingRepository.findById(jobId).orElseThrow(() -> new ResourceNotFoundException("Job not found"));
    }
    // APPLIED -> SHORTLISTED -> INTERVIEW -> SELECTED
    private boolean isAllowed(ApplicationStatus from, ApplicationStatus to) {
        return switch (from) {
            case APPLIED -> to == ApplicationStatus.SHORTLISTED || to == ApplicationStatus.REJECTED;
            case SHORTLISTED -> to == ApplicationStatus.INTERVIEW || to == ApplicationStatus.REJECTED;
            case INTERVIEW -> to == ApplicationStatus.SELECTED || to == ApplicationStatus.REJECTED;
            case SELECTED, REJECTED -> false;
        };
    }

    private ApplicationResponse toResponse(Application a) {
        StudentProfile s = a.getStudent();
        JobPosting j = a.getJob();
        return ApplicationResponse.builder()
                .id(a.getId())
                .jobId(j.getId())
                .jobTitle(j.getTitle())
                .companyName(j.getCompany().getName())
                .studentId(s.getId())
                .studentName(s.getName())
                .studentEmail(s.getUser().getEmail())
                .rollNo(s.getRollNo())
                .branch(s.getBranch())
                .cgpa(s.getCgpa())
                .phone(s.getPhone())
                .resumePath(s.getResumePath())
                .status(a.getStatus())
                .remarks(a.getRemarks())
                .appliedAt(a.getCreatedAt())
                .updatedAt(a.getUpdatedAt())
                .build();
    }
    @Transactional(readOnly = true)
    public PagedResponse<ApplicationResponse> listAll(ApplicationStatus status, int page, int size) {
        PageRequest pageable = PageRequest.of(
                Math.max(page, 0),
                Math.min(Math.max(size, 1), 50),
                Sort.by(Sort.Direction.DESC, "createdAt"));

        Page<Application> result = (status == null)
                ? applicationRepository.findAll(pageable)
                : applicationRepository.findByStatus(status, pageable);

        return new PagedResponse<>(
                result.getContent().stream().map(this::toResponse).toList(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages());
    }
}