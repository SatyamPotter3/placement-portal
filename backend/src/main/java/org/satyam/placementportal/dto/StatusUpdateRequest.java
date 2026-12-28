package org.satyam.placementportal.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.satyam.placementportal.enums.ApplicationStatus;

@Getter
@Setter
public class StatusUpdateRequest {
    @NotNull
    private ApplicationStatus status;
    @Size(max = 255)
    private String remarks;
}
