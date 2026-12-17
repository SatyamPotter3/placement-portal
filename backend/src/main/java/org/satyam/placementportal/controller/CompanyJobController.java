package org.satyam.placementportal.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.satyam.placementportal.dto.JobRequest;
import org.satyam.placementportal.dto.JobResponse;
import org.satyam.placementportal.service.JobService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/company/jobs")
@RequiredArgsConstructor
public class CompanyJobController {
    private final JobService jobService;
    @PostMapping
    public ResponseEntity<JobResponse> create(Authentication auth, @Valid @RequestBody JobRequest req){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(jobService.createJob(auth.getName(), req));
    }
    @GetMapping
    public ResponseEntity<List<JobResponse>> myJobs(Authentication auth) {
        return ResponseEntity.ok(jobService.listCompanyJobs(auth.getName()));
    }
    @PutMapping("/{id}")
    public ResponseEntity<JobResponse> update(Authentication auth,@PathVariable Long id,@Valid @RequestBody JobRequest req){
        return ResponseEntity.ok(jobService.updateJob(auth.getName(),id,req));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> close(Authentication auth, @PathVariable Long id) {
        jobService.closeJob(auth.getName(), id);
        return ResponseEntity.noContent().build();
    }
}
