package com.employee.service;

import com.employee.dto.AuthRequest;
import com.employee.dto.AuthResponse;
import com.employee.dto.SignupRequest;
import com.employee.entity.Employee;
import com.employee.repository.EmployeeRepository;
import com.employee.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthResponse login(AuthRequest authRequest) {
        Employee employee = employeeRepository.findByEmployeeId(authRequest.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Invalid Employee ID or Password"));

        if (!passwordEncoder.matches(authRequest.getPassword(), employee.getPassword())) {
            throw new RuntimeException("Invalid Employee ID or Password");
        }

        if (!employee.getIsActive()) {
            throw new RuntimeException("Employee account is inactive");
        }

        String token = jwtTokenProvider.generateToken(employee.getEmployeeId());
        return new AuthResponse(token, "Login successful", employee.getId(), employee.getName());
    }

    public AuthResponse signup(SignupRequest signupRequest) {
        // Check if employee already exists
        if (employeeRepository.findByEmployeeId(signupRequest.getEmployeeId()).isPresent()) {
            throw new RuntimeException("Employee ID already exists");
        }

        if (employeeRepository.findByOfficeEmail(signupRequest.getOfficeEmail()).isPresent()) {
            throw new RuntimeException("Office email already exists");
        }

        // Create new employee
        Employee employee = new Employee();
        employee.setName(signupRequest.getName());
        employee.setEmployeeId(signupRequest.getEmployeeId());
        employee.setPassword(signupRequest.getPasswordConfirmation());
        employee.setOfficeEmail(signupRequest.getOfficeEmail());
        employee.setIsActive(true);

        Employee savedEmployee = employeeRepository.save(employee);

        String token = jwtTokenProvider.generateToken(savedEmployee.getEmployeeId());
        return new AuthResponse(token, "Signup successful", savedEmployee.getId(), savedEmployee.getName());
    }
}