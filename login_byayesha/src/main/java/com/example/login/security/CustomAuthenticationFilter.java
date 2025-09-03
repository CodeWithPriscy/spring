package com.example.login.security;

import com.example.login.dto.EngineerLoginDto;
import com.example.login.dto.LoginResponse; // Import the new DTO
import com.example.login.service.JwtService; // Import JwtService
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType; // Import MediaType
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails; // Import UserDetails
import org.springframework.security.web.authentication.AbstractAuthenticationProcessingFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import java.io.IOException;

// NOTE: We removed the @Component annotation. This filter will be created as a @Bean in SecurityConfig.
public class CustomAuthenticationFilter extends AbstractAuthenticationProcessingFilter {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final JwtService jwtService; // Dependency for generating JWT

    // Updated constructor to accept JwtService
    public CustomAuthenticationFilter(AuthenticationManager authenticationManager, JwtService jwtService) {
        super(new AntPathRequestMatcher("/api/auth/login", "POST")); // Target the /login endpoint
        setAuthenticationManager(authenticationManager);
        this.jwtService = jwtService; // Set the JwtService
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request,
                                                HttpServletResponse response)
                                                throws AuthenticationException, IOException {
        if (!"POST".equalsIgnoreCase(request.getMethod())) {
            throw new AuthenticationServiceException("Authentication method not supported: " + request.getMethod());
        }

        EngineerLoginDto loginDto = objectMapper.readValue(request.getInputStream(), EngineerLoginDto.class);
        UsernamePasswordAuthenticationToken authRequest =
                new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword());

        return getAuthenticationManager().authenticate(authRequest);
    }

    // --- THIS IS THE CRITICAL FIX ---
    @Override
    protected void successfulAuthentication(HttpServletRequest request,
                                            HttpServletResponse response,
                                            FilterChain chain,
                                            Authentication authResult)
                                            throws IOException, ServletException {
        // Generate the JWT token
        String token = jwtService.generateToken(authResult);

        // Get the username from the authenticated principal
        UserDetails userDetails = (UserDetails) authResult.getPrincipal();
        String username = userDetails.getUsername();

        // Create the structured JSON response
        LoginResponse loginResponse = new LoginResponse(token, username, "Login successful");

        // Set response headers and write the JSON to the response body
        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.getWriter().write(objectMapper.writeValueAsString(loginResponse));
        response.getWriter().flush();
    }

    @Override
    protected void unsuccessfulAuthentication(HttpServletRequest request,
                                              HttpServletResponse response,
                                              AuthenticationException failed)
                                              throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        // Provide a more structured error response
        String jsonError = objectMapper.writeValueAsString(java.util.Collections.singletonMap("message", "Login failed: " + failed.getMessage()));
        response.getWriter().write(jsonError);
        response.getWriter().flush();
    }
}