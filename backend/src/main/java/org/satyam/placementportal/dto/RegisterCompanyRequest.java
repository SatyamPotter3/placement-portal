package org.satyam.placementportal.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterCompanyRequest {
    @NotBlank
    @Email
    private String email;
    @NotBlank
    @Size(min = 6, message = "must be at least 6 characters")
    private String password;
    @NotBlank
    private String name;
    private String website;
    private String industry;
    private String description;
}