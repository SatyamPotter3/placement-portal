package org.satyam.placementportal.controller;

import lombok.RequiredArgsConstructor;
import org.satyam.placementportal.dto.ApplicationResponse;
import org.satyam.placementportal.dto.EligibilityResult;
import org.satyam.placementportal.service.ApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentApplicationController {
    private final ApplicationService applicationService;
    @GetMapping("/jobs/{jobId}/eligibility")
    public ResponseEntity<EligibilityResult> eligibility(Authentication auth,
                                                         @PathVariable Long jobId) {
        return ResponseEntity.ok(applicationService.checkEligibility(auth.getName(), jobId));
    }
    @PostMapping("/jobs/{jobId}/apply")
    public ResponseEntity<ApplicationResponse> apply(Authentication auth,@PathVariable Long jobId){
        return ResponseEntity.status(HttpStatus.CREATED).body(applicationService.apply(auth.getName(), jobId));
    }
    @GetMapping("/applications")
    public ResponseEntity<List<ApplicationResponse>> myApplications(Authentication auth){
        return ResponseEntity.ok(applicationService.myApplications(auth.getName()));
    }
}
