package org.satyam.placementportal.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
    @Builder
    public class CompanyDto {
        private Long id;
        private String email;
        private String name;
        private String website;
        private String industry;
        private String description;
        private boolean approved;
}
