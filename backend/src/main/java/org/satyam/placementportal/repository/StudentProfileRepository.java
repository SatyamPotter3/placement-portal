package org.satyam.placementportal.repository;

import org.satyam.placementportal.entity.StudentProfile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;
public interface StudentProfileRepository extends JpaRepository<StudentProfile, Long> {

    Optional<StudentProfile> findByUserId(Long userId);
    Optional<StudentProfile> findByUserEmail(String email);
    boolean existsByRollNo(String rollNo);
    @EntityGraph(attributePaths = "user")
    Page<StudentProfile> findByNameContainingIgnoreCaseOrRollNoContainingIgnoreCase(
            String name, String rollNo, Pageable pageable);
    @Override
    @EntityGraph(attributePaths = "user")
    Page<StudentProfile> findAll(Pageable pageable);
    @Query("select s.branch, count(s) from StudentProfile s group by s.branch")
    List<Object[]> countStudentsPerBranch();
}