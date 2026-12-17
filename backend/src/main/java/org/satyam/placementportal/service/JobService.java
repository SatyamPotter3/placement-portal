package org.satyam.placementportal.service;

import lombok.RequiredArgsConstructor;
import org.satyam.placementportal.dto.JobRequest;
import org.satyam.placementportal.dto.JobResponse;
import org.satyam.placementportal.dto.PagedResponse;
import org.satyam.placementportal.entity.Company;
import org.satyam.placementportal.entity.JobPosting;
import org.satyam.placementportal.exception.ForbiddenException;
import org.satyam.placementportal.exception.ResourceNotFoundException;
import org.satyam.placementportal.repository.JobPostingRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {
    private final JobPostingRepository jobPostingRepository;
    private final CompanyService companyService;

    @Transactional
    public JobResponse createJob(String companyEmail, JobRequest req) {
        Company company = companyService.findByEmail(companyEmail);
        if (!company.isApproved()) {
            throw new ForbiddenException("Your company is not approved yet");
        }
        JobPosting job = new JobPosting();
        job.setCompany(company);
        applyRequest(job, req);
        return toResponse(jobPostingRepository.save(job));
    }

    @Transactional
    public JobResponse updateJob(String companyEmail, Long jobId, JobRequest req) {
        JobPosting job = findOwnedJob(companyEmail, jobId);
        applyRequest(job, req);
        return toResponse(jobPostingRepository.save(job));
    }
    @Transactional
    public void closeJob(String companyEmail, Long jobId) {
        JobPosting job = findOwnedJob(companyEmail, jobId);
        job.setActive(false);
        jobPostingRepository.save(job);
    }

    @Transactional(readOnly = true)
    public List<JobResponse> listCompanyJobs(String companyEmail) {
        Company company = companyService.findByEmail(companyEmail);
        return jobPostingRepository.findByCompanyIdOrderByCreatedAtDesc(company.getId())
                .stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public PagedResponse<JobResponse> browse(String q, int page, int size) {
        PageRequest pageable = PageRequest.of(
                Math.max(page, 0),
                Math.min(Math.max(size, 1), 50),
                Sort.by(Sort.Direction.DESC, "createdAt"));

        Page<JobPosting> result = jobPostingRepository.search(
                LocalDate.now(), q == null ? "" : q.trim(), pageable);
        return new PagedResponse<>(
                result.getContent().stream().map(this::toResponse).toList(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages());

    }
    @Transactional(readOnly = true)
    public JobResponse getJob(Long id){
        JobPosting job = jobPostingRepository.findById(id)
                .filter(JobPosting::isActive)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));
        return toResponse(job);
    }
    private JobPosting findOwnedJob(String companyEmail,Long jobId){
       Company company=companyService.findByEmail(companyEmail);
       return jobPostingRepository.findByIdAndCompanyId(jobId, company.getId()).orElseThrow(()-> new ResourceNotFoundException("Job not found"));
    }
    private void applyRequest(JobPosting job, JobRequest req) {
        job.setTitle(req.getTitle());
        job.setDescription(req.getDescription());
        job.setLocation(req.getLocation());
        job.setJobType(req.getJobType());
        job.setMaxBacklogs(req.getMaxBacklogs());
        job.setAllowedBranches(req.getAllowedBranches());
        job.setPackageLpa(req.getPackageLpa());
        job.setMinCgpa(req.getMinCgpa());
        job.setDeadline(req.getDeadline());
}
    private JobResponse toResponse(JobPosting j){
        return JobResponse.builder()
                .id(j.getId())
                .companyId(j.getCompany().getId())
                .companyName(j.getCompany().getName())
                .allowedBranches(j.getAllowedBranches())
                .title(j.getTitle())
                .jobType(j.getJobType())
                .description(j.getDescription())
                .packageLpa(j.getPackageLpa())
                .location(j.getLocation())
                .maxBacklogs(j.getMaxBacklogs())
                .minCgpa(j.getMinCgpa())
                .deadline(j.getDeadline())
                .active(j.isActive())
                .createdAt(j.getCreatedAt())
                .build();
    }}