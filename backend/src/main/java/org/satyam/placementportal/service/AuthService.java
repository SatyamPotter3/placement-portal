package org.satyam.placementportal.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.satyam.placementportal.dto.AuthResponse;
import org.satyam.placementportal.dto.LoginRequest;
import org.satyam.placementportal.dto.RegisterCompanyRequest;
import org.satyam.placementportal.dto.RegisterStudentRequest;
import org.satyam.placementportal.entity.Company;
import org.satyam.placementportal.entity.StudentProfile;
import org.satyam.placementportal.entity.User;
import org.satyam.placementportal.enums.Role;
import org.satyam.placementportal.exception.DuplicateResourceException;
import org.satyam.placementportal.repository.CompanyRepository;
import org.satyam.placementportal.repository.StudentProfileRepository;
import org.satyam.placementportal.repository.UserRepository;
import org.satyam.placementportal.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final StudentProfileRepository studentRepository;
    private final CompanyRepository companyRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    @Transactional
    public AuthResponse registerStudent(RegisterStudentRequest req){
        String email=req.getEmail().trim().toLowerCase();
        if(userRepository.existsByEmail(email)){
            throw new DuplicateResourceException("Email already registered");
        }
        if(studentRepository.existsByRollNo(req.getRollNo())){
            throw new DuplicateResourceException("Roll Number already registered");
        }
        User user=createUser(email,req.getPassword(), Role.STUDENT);
        StudentProfile profile=new StudentProfile();
        profile.setUser(user);
        profile.setName(req.getName());
        profile.setRollNo(req.getRollNo());
        profile.setBranch(req.getBranch());
        profile.setCgpa(req.getCgpa());
        profile.setBacklogs(req.getBacklogs());
        profile.setPhone(req.getPhone());
        profile.setGraduationYear(req.getGraduationYear());
        studentRepository.save(profile);
        return buildResponse(user);
    }
    @Transactional
    public AuthResponse registerCompany(RegisterCompanyRequest req){
        String email = req.getEmail().trim().toLowerCase();
        if (userRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("Email already registered");
        }

        User user = createUser(email, req.getPassword(), Role.COMPANY);
        Company company=new Company();
        company.setUser(user);
        company.setName(req.getName());
        company.setWebsite(req.getWebsite());
        company.setIndustry(req.getIndustry());
        company.setDescription(req.getDescription());
        company.setApproved(false);
        companyRepository.save(company);
        return buildResponse(user);
        }
    public AuthResponse login(LoginRequest req) {
        String email = req.getEmail().trim().toLowerCase();
authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email,req.getPassword()));
        User user = userRepository.findByEmail(email).orElseThrow();
        return buildResponse(user);
    }
    private User createUser(String email, String rawPassword, Role role) {
        User user = new User();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRole(role);
        return userRepository.save(user);
    }
    private AuthResponse buildResponse(User user) {
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
        return new AuthResponse(token, user.getRole().name(), user.getEmail());
    }
}




