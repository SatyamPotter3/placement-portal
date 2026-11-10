package org.satyam.placementportal.service;

import lombok.RequiredArgsConstructor;
import org.satyam.placementportal.dto.CompanyDto;
import org.satyam.placementportal.dto.UpdateCompanyProfileRequest;
import org.satyam.placementportal.entity.Company;
import org.satyam.placementportal.exception.ResourceNotFoundException;
import org.satyam.placementportal.repository.CompanyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CompanyService {
private final CompanyRepository companyRepository;
@Transactional(readOnly = true)
public CompanyDto getProfile(String email){
return toDto(findByEmail(email));
}
    @Transactional
    public CompanyDto updateProfile(String email, UpdateCompanyProfileRequest req) {
        Company company = findByEmail(email);
        company.setName(req.getName());
        company.setWebsite(req.getWebsite());
        company.setIndustry(req.getIndustry());
        company.setDescription(req.getDescription());
        return toDto(companyRepository.save(company));
    }
    public Company findByEmail(String email) {
        return companyRepository.findByUserEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Company profile not found"));
    }
    public CompanyDto toDto(Company c){
    return CompanyDto.builder().id(c.getId())
    .email(c.getUser().getEmail())
                .name(c.getName())
                .website(c.getWebsite())
                .industry(c.getIndustry())
                .description(c.getDescription())
                .approved(c.isApproved())
                .build();
    }

}
