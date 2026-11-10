package org.satyam.placementportal.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.satyam.placementportal.dto.AuthResponse;
import org.satyam.placementportal.dto.LoginRequest;
import org.satyam.placementportal.dto.RegisterCompanyRequest;
import org.satyam.placementportal.dto.RegisterStudentRequest;
import org.satyam.placementportal.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    @PostMapping("/register/student")
    public ResponseEntity<AuthResponse> registerStudent(
            @Valid @RequestBody RegisterStudentRequest req){
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerStudent(req));
    }
    @PostMapping("/register/company")
    public ResponseEntity<AuthResponse> registerCompany(
            @Valid @RequestBody RegisterCompanyRequest req){
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerCompany(req));

    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
        return ResponseEntity.ok(authService.login(req));
    }

}
