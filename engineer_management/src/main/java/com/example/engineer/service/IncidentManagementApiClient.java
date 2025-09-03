package com.example.engineer.service;

import com.example.engineer.dto.EngineerMappingResponseDto;
import com.example.engineer.dto.IncidentResponseDto;
import com.example.engineer.dto.IncidentUpdateStatusDto;
import jakarta.servlet.http.HttpServletRequest; // Import this
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils; // Import this
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Component
public class IncidentManagementApiClient {

    private final RestTemplate restTemplate;
    private final HttpServletRequest currentRequest; // Inject the current HTTP request to access its headers

    @Value("${incident_management.url}")
    private String incidentManagementBaseUrl;

    @Autowired
    public IncidentManagementApiClient(RestTemplate restTemplate, HttpServletRequest currentRequest) {
        this.restTemplate = restTemplate;
        this.currentRequest = currentRequest;
    }

    // This method is now corrected to propagate the JWT token properly
    private HttpHeaders createHeadersWithAuth() {
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        
        // Extract the Authorization header from the incoming request and forward it
        final String authHeader = currentRequest.getHeader("Authorization");

        if (StringUtils.hasText(authHeader) && authHeader.startsWith("Bearer ")) {
            headers.set("Authorization", authHeader);
        } else {
            System.err.println("Warning: No JWT found in the current request to propagate to incident_management.");
        }
        return headers;
    }
    
    // The rest of the methods in this class remain the same, as they correctly use the createHeadersWithAuth() method above.

    public Optional<EngineerMappingResponseDto> getEngineerProfile(String engId) {
        String url = incidentManagementBaseUrl + "/api/local-engineers/" + engId;
        HttpHeaders headers = createHeadersWithAuth();

        try {
            ResponseEntity<EngineerMappingResponseDto> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    new HttpEntity<>(headers),
                    EngineerMappingResponseDto.class
            );
            return Optional.ofNullable(response.getBody());
        } catch (HttpClientErrorException.NotFound e) {
            System.out.println("Engineer profile not found in incident_management for ID: " + engId);
            return Optional.empty();
        } catch (Exception e) {
            System.err.println("Error fetching engineer profile from incident_management for ID " + engId + ": " + e.getMessage());
            return Optional.empty();
        }
    }

    public List<IncidentResponseDto> getMyAssignedIncidents(String engId) {
        String url = incidentManagementBaseUrl + "/api/incidents/me";
        HttpHeaders headers = createHeadersWithAuth();

        try {
            ResponseEntity<IncidentResponseDto[]> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    new HttpEntity<>(headers),
                    IncidentResponseDto[].class
            );
            return response.getBody() != null ? Arrays.asList(response.getBody()) : Collections.emptyList();
        } catch (Exception e) {
            System.err.println("Error fetching assigned incidents from incident_management for engineer " + engId + ": " + e.getMessage());
            return Collections.emptyList();
        }
    }
    
    public IncidentResponseDto updateIncidentStatus(String engineerEngId, String incId, String status, String resolutionDescription) {
        String url = incidentManagementBaseUrl + "/api/incidents/" + incId + "/status";
        HttpHeaders headers = createHeadersWithAuth();
        headers.setContentType(MediaType.APPLICATION_JSON);

        IncidentUpdateStatusDto updateDto = new IncidentUpdateStatusDto();
        updateDto.setStatus(status);
        updateDto.setResolutionDescription(resolutionDescription);
        
        HttpEntity<IncidentUpdateStatusDto> requestEntity = new HttpEntity<>(updateDto, headers);

        try {
            ResponseEntity<IncidentResponseDto> response = restTemplate.exchange(
                    url,
                    HttpMethod.PUT,
                    requestEntity,
                    IncidentResponseDto.class
            );
            return response.getBody();
        } catch (Exception e) {
            System.err.println("Error updating incident status in incident_management for engineer " + engineerEngId + ", incident " + incId + ": " + e.getMessage());
            throw new RuntimeException("Failed to update incident status in incident_management", e);
        }
    }
}