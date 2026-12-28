package org.satyam.placementportal.service;

import org.satyam.placementportal.dto.EligibilityResult;
import org.satyam.placementportal.entity.JobPosting;
import org.satyam.placementportal.entity.StudentProfile;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@Service
public class EligibilityService {
    public EligibilityResult check(StudentProfile student, JobPosting job) {
        List<String> reasons = new ArrayList<>();
        if (!job.isActive()) {
            reasons.add("This job is no longer open");
        }
        if (job.getDeadline() != null && job.getDeadline().isBefore(LocalDate.now())) {
            reasons.add("The application deadline (" + job.getDeadline() + " ) has passed");
        }
        if (job.getMinCgpa() != null) {
            if (student.getCgpa() == null) {
                reasons.add("Your CGPA is not set in your profile");
            } else if (student.getCgpa() < job.getMinCgpa()) {
                reasons.add(String.format(Locale.ROOT,
                        "CGPA %.2f is below the required %.2f", student.getCgpa(), job.getMinCgpa()));
            }}
        if (job.getMaxBacklogs() != null) {
            int backlogs = student.getBacklogs() == null ? 0 : student.getBacklogs();
            if (backlogs > job.getMaxBacklogs()) {
                reasons.add("You have " + backlogs + " backlog(s), but at most "
                        + job.getMaxBacklogs() + " allowed");
            }}
        String allowed = job.getAllowedBranches();
        if (allowed != null && !allowed.isBlank()) {
            List<String> branches = Arrays.stream(allowed.split(","))
                    .map(String::trim)
                    .filter(b -> !b.isEmpty())
                    .toList();
            boolean branchOk=student.getBranch()!=null && branches.stream().anyMatch(b -> b.equalsIgnoreCase(student.getBranch().trim()));
            if(!branchOk){
                reasons.add("Your branch (" + student.getBranch()
                        + ") is not eligible. Allowed: " + String.join(", ", branches));
            }
        } return new EligibilityResult(reasons.isEmpty(), reasons);
    }
}