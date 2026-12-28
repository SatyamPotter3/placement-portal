package org.satyam.placementportal.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.satyam.placementportal.dto.ApplicationResponse;
import org.satyam.placementportal.dto.StatusUpdateRequest;
import org.satyam.placementportal.service.ApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/company")
@RequiredArgsConstructor
public class CompanyApplicationController {
    private final ApplicationService applicationService;
    @GetMapping("/jobs/{jobId}/applicants")
    public ResponseEntity<List<ApplicationResponse>> applicants(Authentication auth, @PathVariable Long jobId){
        return ResponseEntity.ok(applicationService.applicantsForJob(auth.getName(), jobId));
    }
    @PatchMapping("/applications/{id}/status")
    public ResponseEntity<ApplicationResponse> updateStatus(
            Authentication auth,
            @PathVariable Long id,
            @Valid @RequestBody StatusUpdateRequest req) {
        return ResponseEntity.ok(applicationService.updateStatus(auth.getName(), id,req));
    }
}
