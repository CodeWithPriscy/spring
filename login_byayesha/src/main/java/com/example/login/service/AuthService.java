package com.example.login.service;

import com.example.login.dto.EngineerLoginDto;
import com.example.login.dto.LoginResponse; // Import LoginResponse
import com.example.login.model.EngineerLoginModel;
import com.example.login.repository.EngineerLoginRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails; // Import UserDetails
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final EngineerLoginRepository engineerRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Autowired
    public AuthService(
        EngineerLoginRepository engineerRepository,
        PasswordEncoder passwordEncoder,
        AuthenticationManager authenticationManager,
        JwtService jwtService
    ) {
        this.engineerRepository = engineerRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    /**
     * Authenticates a user and returns a structured LoginResponse object.
     * @param loginDto The DTO containing the user's email and password.
     * @return A LoginResponse object with the token, username, and a message.
     */
    public LoginResponse authenticateAndGetResponse(EngineerLoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        String token = jwtService.generateToken(authentication);
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        
        return new LoginResponse(token, userDetails.getUsername(), "Login successful");
    }

    // This method is now redundant but kept in case it's used elsewhere.
    public String authenticate(EngineerLoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return jwtService.generateToken(authentication);
    }

    public boolean resetEngineerPassword(String email, String newPassword) {
        Optional<EngineerLoginModel> optionalEngineer = Optional.ofNullable(engineerRepository.findByEmail(email));

        if (optionalEngineer.isPresent()) {
            EngineerLoginModel engineer = optionalEngineer.get();
            String encodedPassword = passwordEncoder.encode(newPassword);
            engineer.setPassword(encodedPassword);
            engineerRepository.save(engineer);
            return true;
        }
        return false;
    }
}