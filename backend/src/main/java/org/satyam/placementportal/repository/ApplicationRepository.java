package org.satyam.placementportal.repository;

import org.satyam.placementportal.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application,Long>{
    boolean existsByStudentIdAndJobId(Long studentId, Long jobId);
    List<Application> findByStudentId(Long studentId);
    List<Application> findByJobId(Long jobId);
}
