package org.satyam.placementportal.dto;

import java.util.List;
import java.util.Map;

public record AdminStatsResponse(
    long totalStudents,
    long totalCompanies,
    long approvedCompanies,
    long pendingCompanies,
    long activeJobs,
    long totalApplications,
    Map<String, Long> applicationsByStatus,
    long placedStudents,
    double placementPercentage,
    Double averagePackageLpa,
    Double highestPackageLpa,
    List<BranchStat> branchStats,
    List<CompanyStat> companyStats)
    {
        public record BranchStat(String branch, long totalStudents,long placedStudents, double placementPercentage) {}
        public record CompanyStat(String companyName, long selectedCount) {}
    }
