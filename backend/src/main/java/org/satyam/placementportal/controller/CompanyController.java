package org.satyam.placementportal.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.satyam.placementportal.dto.CompanyDto;
import org.satyam.placementportal.dto.UpdateCompanyProfileRequest;
import org.satyam.placementportal.service.CompanyService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/company")
@RequiredArgsConstructor
public class CompanyController {
    private final CompanyService companyService;
    @GetMapping("/profile")
    public ResponseEntity<CompanyDto> getProfile(Authentication auth){
        return ResponseEntity.ok(companyService.getProfile(auth.getName()));
    }
    @PutMapping("/profile")
    public ResponseEntity<CompanyDto> updateProfile(Authentication auth,@Valid @RequestBody UpdateCompanyProfileRequest req){
        return ResponseEntity.ok(companyService.updateProfile(auth.getName(),req));
    }
}
