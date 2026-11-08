package org.satyam.placementportal.controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.satyam.placementportal.dto.StudentProfileDto;
import org.springframework.security.core.Authentication;
import org.satyam.placementportal.service.StudentService;
import org.satyam.placementportal.dto.UpdateStudentProfileRequest;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;
    @GetMapping("/profile")
    public ResponseEntity<StudentProfileDto> getProfile(Authentication auth) {
        return ResponseEntity.ok(studentService.getProfile(auth.getName()));
    }
    @PutMapping("/profile")
    public ResponseEntity<StudentProfileDto> updateProfile(Authentication auth, @Valid @RequestBody UpdateStudentProfileRequest req){
        return ResponseEntity.ok(studentService.updateProfile(auth.getName(),req));
    }
}
