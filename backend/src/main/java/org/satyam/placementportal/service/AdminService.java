package org.satyam.placementportal.service;
import lombok.RequiredArgsConstructor;
import org.satyam.placementportal.dto.CompanyDto;
import org.satyam.placementportal.entity.Company;
import org.satyam.placementportal.exception.ResourceNotFoundException;
import org.satyam.placementportal.repository.CompanyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
@RequiredArgsConstructor
public class AdminService {
    private final CompanyRepository companyRepository;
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
    private CompanyDto toDto(Company c) {
        return CompanyDto.builder()
                .id(c.getId())
                .email(c.getUser().getEmail())
                .name(c.getName())
                .website(c.getWebsite())
                .industry(c.getIndustry())
                .description(c.getDescription())
                .approved(c.isApproved())
                .build();
    }
}