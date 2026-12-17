package org.satyam.placementportal.controller;

import lombok.RequiredArgsConstructor;
import org.satyam.placementportal.dto.CompanyDto;
import org.satyam.placementportal.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService adminService;
    @GetMapping("/companies/pending")
    public ResponseEntity<List<CompanyDto>> pending() {
        return ResponseEntity.ok(adminService.pendingCompanies());
    }
    @PatchMapping("/companies/{id}/approve")
    public ResponseEntity <CompanyDto> approve(@PathVariable Long id){
        return ResponseEntity.ok(adminService.approveCompany(id));
    }
}
