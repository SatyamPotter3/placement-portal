package org.satyam.placementportal.controller;

import lombok.RequiredArgsConstructor;
import org.satyam.placementportal.dto.*;
import org.satyam.placementportal.enums.ApplicationStatus;
import org.satyam.placementportal.service.AdminService;
import org.satyam.placementportal.service.ApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;
    private final ApplicationService applicationService;

    @GetMapping("/companies/pending")
    public ResponseEntity<List<CompanyDto>> pending() {
        return ResponseEntity.ok(adminService.pendingCompanies());
    }

    @PatchMapping("/companies/{id}/approve")
    public ResponseEntity<CompanyDto> approve(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.approveCompany(id));
    }
    @GetMapping("/applications")
    public ResponseEntity<PagedResponse<ApplicationResponse>> applications(
            @RequestParam(required = false) ApplicationStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(applicationService.listAll(status, page, size));
    }
    @GetMapping("/stats")
    public ResponseEntity<AdminStatsResponse> stats() {
        return ResponseEntity.ok(adminService.stats());
    }
@GetMapping("/students")
    public ResponseEntity<PagedResponse<StudentProfileDto>> Students(
    @RequestParam(defaultValue = "") String q,
    @RequestParam(defaultValue = "0") int page,
    @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(adminService.getStudents(q, page, size));
}
}