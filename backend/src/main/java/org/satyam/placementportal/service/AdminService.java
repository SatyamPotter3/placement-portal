package org.satyam.placementportal.service;

import lombok.RequiredArgsConstructor;
import org.satyam.placementportal.dto.AdminStatsResponse;
import org.satyam.placementportal.dto.CompanyDto;
import org.satyam.placementportal.dto.PagedResponse;
import org.satyam.placementportal.dto.StudentProfileDto;
import org.satyam.placementportal.entity.Company;
import org.satyam.placementportal.entity.StudentProfile;
import org.satyam.placementportal.enums.ApplicationStatus;
import org.satyam.placementportal.exception.ResourceNotFoundException;
import org.satyam.placementportal.repository.ApplicationRepository;
import org.satyam.placementportal.repository.CompanyRepository;
import org.satyam.placementportal.repository.JobPostingRepository;
import org.satyam.placementportal.repository.StudentProfileRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final CompanyRepository companyRepository;
    private final StudentProfileRepository studentProfileRepository;
    private final JobPostingRepository jobPostingRepository;
    private final ApplicationRepository applicationRepository;
    private final StudentService studentService;

    //Company approval
    @Transactional(readOnly = true)
    public List<CompanyDto> pendingCompanies() {
        return companyRepository.findByApproved(false).stream().map(this::toDto).toList();
    }
    @Transactional
    public CompanyDto approveCompany(Long companyId) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));
        company.setApproved(true);
        return toDto(companyRepository.save(company));
    }
    //Students list

    @Transactional(readOnly = true)
    public PagedResponse<StudentProfileDto> getStudents(String q, int page, int size) {
        Pageable pageable = PageRequest.of(
                Math.max(page, 0),
                Math.min(Math.max(size, 1), 50),
                Sort.by("name").ascending().and(Sort.by("id").ascending()));

        String term = (q == null) ? "" : q.trim();
        Page<StudentProfile> result = term.isEmpty()
                ? studentProfileRepository.findAll(pageable)
                : studentProfileRepository
                .findByNameContainingIgnoreCaseOrRollNoContainingIgnoreCase(term, term, pageable);
        return new PagedResponse<>(
                result.getContent().stream().map(studentService::toDto).toList(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages());
    }
    //Stats
    @Transactional(readOnly = true)
    public AdminStatsResponse stats() {
        long totalStudents = studentProfileRepository.count();
        long placedStudents =
                applicationRepository.countDistinctStudentsByStatus(ApplicationStatus.SELECTED);
        Map<String, Long> byStatus = new LinkedHashMap<>();
        for (ApplicationStatus s : ApplicationStatus.values()) {
            byStatus.put(s.name(), 0L);
        }
        long totalApplications = 0;
        for (Object[] row : applicationRepository.countGroupedByStatus()) {
            long count = ((Number) row[1]).longValue();
            byStatus.put(((ApplicationStatus) row[0]).name(), count);
            totalApplications += count;
        }
        // branch-wise:how many students were placed
        Map<String, Long> placedByBranch = new HashMap<>();
        for (Object[] row : applicationRepository.countPlacedByBranch(ApplicationStatus.SELECTED)) {
            placedByBranch.put(branchLabel(row[0]), ((Number) row[1]).longValue());
        }
        List<AdminStatsResponse.BranchStat> branchStats = new ArrayList<>();
        for (Object[] row : studentProfileRepository.countStudentsPerBranch()) {
            String branch = branchLabel(row[0]);
            long total = ((Number) row[1]).longValue();
            long placedHere = placedByBranch.getOrDefault(branch, 0L);
            branchStats.add(new AdminStatsResponse.BranchStat(
                    branch, total, placedHere, percent(placedHere, total)));
        }
        // company-wise students were selected
        List<AdminStatsResponse.CompanyStat> companyStats =
                applicationRepository.countByCompany(ApplicationStatus.SELECTED).stream()
                        .map(r -> new AdminStatsResponse.CompanyStat(
                                (String) r[0], ((Number) r[1]).longValue()))
                        .toList();
        return new AdminStatsResponse(
                totalStudents,
                companyRepository.count(),
                companyRepository.countByApproved(true),
                companyRepository.countByApproved(false),
                jobPostingRepository.countByActive(true),
                totalApplications,
                byStatus,
                placedStudents,
                percent(placedStudents, totalStudents),
                round2(applicationRepository.averagePackage(ApplicationStatus.SELECTED)),
                round2(applicationRepository.highestPackage(ApplicationStatus.SELECTED)),
                branchStats,
                companyStats);
    }
    //helpers
    private String branchLabel(Object branch) {
        return (branch == null || branch.toString().isBlank()) ? "Unknown" : branch.toString();
    }
    private double percent(long part, long total) {
        if (total == 0) return 0.0;
        return Math.round(part * 1000.0 / total) / 10.0;
    }
    private Double round2(Double value) {
        return value == null ? null : Math.round(value * 100.0) / 100.0;
    }
    private CompanyDto toDto(Company c) {
        return CompanyDto.builder()
                .id(c.getId())
                .email(c.getUser().getEmail())
                .name(c.getName())
                .website(c.getWebsite())
                .industry(c.getIndustry())
                .description(c.getDescription())
                .approved(c.isApproved())
                .build();}
}