package org.satyam.placementportal.repository;

import org.satyam.placementportal.entity.JobPosting;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobPostingRepository extends JpaRepository<JobPosting,Long> {
    List<JobPosting> findByCompanyId(Long companyId);
}
