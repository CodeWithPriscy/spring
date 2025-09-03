package com.example.engineer.service;

import com.example.engineer.dto.EngineerDashboardDto;
import com.example.engineer.dto.EngineerMappingResponseDto;
import com.example.engineer.dto.IncidentResponseDto;
import com.example.engineer.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

/**
 * Service to orchestrate data retrieval for the engineer's dashboard.
 * It communicates with the incident_management microservice to get engineer-specific data.
 */
@Service
public class EngineerDashboardService {

    @Autowired
    private IncidentManagementApiClient incidentManagementApiClient;

    public EngineerDashboardDto getDashboardDataForEngineer(String engineerEngId) {
        EngineerMappingResponseDto engineerProfile = incidentManagementApiClient.getEngineerProfile(engineerEngId)
                .orElseThrow(() -> new ResourceNotFoundException("Engineer profile not found for ID: " + engineerEngId + " in incident_management service."));

        List<IncidentResponseDto> assignedIncidents = incidentManagementApiClient.getMyAssignedIncidents(engineerEngId);
        
        EngineerDashboardDto dashboardDto = new EngineerDashboardDto();
        dashboardDto.setEngineerId(engineerProfile.getEngId());
        dashboardDto.setEngineerName(engineerProfile.getEngineerName());
        dashboardDto.setEmail(engineerProfile.getEmail());
        dashboardDto.setRegion(engineerProfile.getRegion());
        dashboardDto.setAreas(engineerProfile.getAreas());
        dashboardDto.setAssignedIncidents(assignedIncidents);

        return dashboardDto;
    }
    
    public IncidentResponseDto updateIncidentStatus(String engineerEngId, String incId, String status, String resolutionDescription) {
        return incidentManagementApiClient.updateIncidentStatus(engineerEngId, incId, status, resolutionDescription);
    }
}

