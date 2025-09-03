package com.example.admin.service;

import com.example.admin.model.AdminIncidentDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Service
public class AdminDashboardService {

    private final RestTemplate restTemplate;

    @Value("${incident.service.url}")
    private String incidentServiceUrl;

    public AdminDashboardService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<AdminIncidentDto> getTodayIncidents() {
        // Call the incident_management service's new endpoint
        String url = incidentServiceUrl + "/api/incidents/today";
        ResponseEntity<List<AdminIncidentDto>> response = restTemplate.exchange(
            url,
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<AdminIncidentDto>>() {}
        );
        return response.getBody();
    }

    public List<AdminIncidentDto> getPendingIncidentsLast7Days() {
        // Call the incident_management service's new endpoint
        String url = incidentServiceUrl + "/api/incidents/pending/last7days";
        ResponseEntity<List<AdminIncidentDto>> response = restTemplate.exchange(
            url,
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<AdminIncidentDto>>() {}
        );
        return response.getBody();
    }
}