package com.example.engineer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO for engineers to update an incident's status and potentially provide a resolution description.
 * This mirrors the DTO in incident_management.
 */
public class IncidentUpdateStatusDto {
    @NotNull(message = "Status cannot be null")
    private String status; // Using String to mirror the Incidentstatus enum from incident_management
    
    @NotBlank
    private String resolutionDescription; 

    // --- Getters and Setters ---
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getResolutionDescription() {
        return resolutionDescription;
    }

    public void setResolutionDescription(String resolutionDescription) {
        this.resolutionDescription = resolutionDescription;
    }
}
