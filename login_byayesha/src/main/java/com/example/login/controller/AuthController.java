package com.example.login.controller;

import com.example.login.dto.EngineerLoginDto;
import com.example.login.dto.LoginResponse; // Import the new DTO
import com.example.login.dto.ResetPasswordRequest;
import com.example.login.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Operation(summary = "Logging in by Engineers")
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody EngineerLoginDto loginDto) {
        // Note: The CustomAuthenticationFilter now handles the successful response.
        // This controller method will only be reached if the filter is removed or bypassed.
        // We are making it correct for consistency and future-proofing.
        LoginResponse response = authService.authenticateAndGetResponse(loginDto);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Reset password by Engineers")
    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@Valid @RequestBody ResetPasswordRequest resetDto) {
        boolean updated = authService.resetEngineerPassword(resetDto.getEmail(), resetDto.getNewPassword());
        if (updated) {
            return new ResponseEntity<>("Password reset successfully for " + resetDto.getEmail(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Password reset failed for " + resetDto.getEmail(), HttpStatus.BAD_REQUEST);
        }
    }
}