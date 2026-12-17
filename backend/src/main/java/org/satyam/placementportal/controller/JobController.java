package org.satyam.placementportal.controller;

import lombok.RequiredArgsConstructor;
import org.satyam.placementportal.dto.JobResponse;
import org.satyam.placementportal.dto.PagedResponse;
import org.satyam.placementportal.service.JobService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {
private final JobService jobService;
@GetMapping
    public ResponseEntity<PagedResponse<JobResponse>> browse(
            @RequestParam(defaultValue = "") String q,
            @RequestParam(defaultValue = "0") int Page,
            @RequestParam(defaultValue = "10") int size){
    return ResponseEntity.ok(jobService.browse(q, Page, size));
}
    @GetMapping("/{id}")
    public ResponseEntity<JobResponse> getJob(@PathVariable Long id) {
        return ResponseEntity.ok(jobService.getJob(id));
    }}
