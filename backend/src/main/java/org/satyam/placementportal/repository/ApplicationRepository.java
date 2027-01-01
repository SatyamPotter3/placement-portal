package org.satyam.placementportal.repository;

import org.satyam.placementportal.entity.Application;
import org.satyam.placementportal.enums.ApplicationStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application,Long>{
    boolean existsByStudentIdAndJobId(Long studentId, Long jobId);
    List<Application> findByStudentIdOrderByCreatedAtDesc(Long studentId);
    List<Application> findByJobIdOrderByCreatedAtDesc(Long jobId);
    //Application will only be found, if it is of this company
    Optional<Application> findByIdAndJobCompanyId(Long id, Long companyId);
    @Override
    @EntityGraph(attributePaths = {"student","student.user","job","job.company"})
    Page<Application> findAll(Pageable pageable);
    @EntityGraph(attributePaths = {"student", "student.user", "job", "job.company"})
    Page<Application> findByStatus(ApplicationStatus status, Pageable pageable);
    @Query("select a.status, count(a) from Application a group by a.status")
    List<Object[]> countGroupedByStatus();
    @Query("select count(distinct a.student.id) from Application a where a.status = :status")
    long countDistinctStudentsByStatus(@Param("status") ApplicationStatus status);
    @Query("""
            select s.branch, count(distinct s.id)
            from Application a join a.student s
            where a.status = :status
            group by s.branch
            """)
    List<Object[]> countPlacedByBranch(@Param("status") ApplicationStatus status);
    @Query("""
            select c.name, count(a)
            from Application a join a.job j join j.company c
            where a.status = :status
            group by c.id, c.name
            order by count(a) desc
            """)
    List<Object[]> countByCompany(@Param("status") ApplicationStatus status);
    @Query("select avg(j.packageLpa) from Application a join a.job j where a.status = :status")
    Double averagePackage(@Param("status") ApplicationStatus status);

    @Query("select max(j.packageLpa) from Application a join a.job j where a.status = :status")
    Double highestPackage(@Param("status") ApplicationStatus status);}
