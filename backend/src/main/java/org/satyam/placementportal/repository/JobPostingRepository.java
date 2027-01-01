package org.satyam.placementportal.repository;
import org.satyam.placementportal.entity.JobPosting;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface JobPostingRepository extends JpaRepository<JobPosting,Long> {
    List<JobPosting> findByCompanyIdOrderByCreatedAtDesc(Long companyId);
    Optional<JobPosting> findByIdAndCompanyId(Long id,Long CompanyId);
    @Query("""
            select j from JobPosting j
            where j.active = true
              and (j.deadline is null or j.deadline >= :today)
              and lower(j.title) like lower(concat('%', :q, '%'))
            """)
    Page<JobPosting> search(@Param("today") LocalDate today, @Param("q") String q, Pageable pageable);
    long countByActive(boolean active);
}
