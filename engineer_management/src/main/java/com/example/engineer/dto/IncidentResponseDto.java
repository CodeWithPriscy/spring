package com.example.engineer.dto;

import java.time.LocalDateTime;

/**
 * DTO to represent IncidentModel data fetched from the incident_management microservice.
 * Note: The Incidentstatus enum is likely defined in incident_management.
 * For this microservice, we will use a String representation or define a local copy if needed.
 * For simplicity in DTO transfer, often a String is used.
 */
public class IncidentResponseDto {
    private String incId;
    private String region;
    private String area;
    private LocalDateTime startTime;
    private LocalDateTime expectedEndTime;
    private String severity;
    private String resolutionDescription;
    private String status; // Changed to String to avoid direct enum dependency from another service
    private LocalDateTime actualEndTime;
    private String assignedEngineerId; // Just the ID of the assigned engineer

    // --- Getters and Setters ---
    public String getIncId() { return incId; }
    public void setIncId(String incId) { this.incId = incId; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public LocalDateTime getExpectedEndTime() { return expectedEndTime; }
    public void setExpectedEndTime(LocalDateTime expectedEndTime) { this.expectedEndTime = expectedEndTime; }
    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }
    public String getResolutionDescription() { return resolutionDescription; }
    public void setResolutionDescription(String resolutionDescription) { this.resolutionDescription = resolutionDescription; }
    public String getStatus() { return status; } // Getter for String status
    public void setStatus(String status) { this.status = status; } // Setter for String status
    public LocalDateTime getActualEndTime() { return actualEndTime; }
    public void setActualEndTime(LocalDateTime actualEndTime) { this.actualEndTime = actualEndTime; }
    public String getAssignedEngineerId() { return assignedEngineerId; }
    public void setAssignedEngineerId(String assignedEngineerId) { this.assignedEngineerId = assignedEngineerId; }
}
