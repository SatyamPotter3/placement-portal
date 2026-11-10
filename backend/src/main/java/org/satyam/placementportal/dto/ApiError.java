package org.satyam.placementportal.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class ApiError {
    private final LocalDateTime timestamp;
    private final int status;
    private final String message;

    public ApiError(int status, String message) {
        this(LocalDateTime.now(), status, message);
    }
}