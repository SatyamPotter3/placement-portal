package org.satyam.placementportal.repository;

import org.satyam.placementportal.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application,Long>{
    boolean existsByStudentIdAndJobId(Long studentId, Long jobId);
    List<Application> findByStudentIdOrderByCreatedAtDesc(Long studentId);
    List<Application> findByJobIdOrderByCreatedAtDesc(Long jobId);
    //Application will only be found, if it is of this company
    Optional<Application> findByIdAndJobCompanyId(Long id, Long companyId);
}
