package org.satyam.placementportal.repository;

import org.satyam.placementportal.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CompanyRepository extends JpaRepository<Company, Long> {
    Optional<Company> findByUserId(Long userId);
    Optional<Company> findByUserEmail(String email);
    List<Company> findByApproved(boolean approved);
    long countByApproved(boolean approved);
}