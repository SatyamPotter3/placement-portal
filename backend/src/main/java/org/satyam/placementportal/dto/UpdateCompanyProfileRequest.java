package org.satyam.placementportal.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
@Getter
    @Setter
    public class UpdateCompanyProfileRequest {
        @NotBlank
        private String name;
        private String website;
        private String industry;
        @Size(max = 2000)
        private String description;
    }
