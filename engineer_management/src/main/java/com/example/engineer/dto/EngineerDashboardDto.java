package com.example.engineer.dto;

import java.util.List;

/**
 * DTO to aggregate all information needed for an engineer's dashboard.
 * This combines engineer profile details and their assigned incidents.
 */
public class EngineerDashboardDto {
    private String engineerId; // Corresponds to engId from EngineerMappingModel
    private String engineerName;
    private String email;
    private String region;
    private String areas; // Engineer's areas of operation (as a single String)
    private List<IncidentResponseDto> assignedIncidents; // Incidents assigned to this engineer

    // --- Getters and Setters ---
    public String getEngineerId() { return engineerId; }
    public void setEngineerId(String engineerId) { this.engineerId = engineerId; }
    public String getEngineerName() { return engineerName; }
    public void setEngineerName(String engineerName) { this.engineerName = engineerName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public String getAreas() { return areas; }
    public void setAreas(String areas) { this.areas = areas; }
    public List<IncidentResponseDto> getAssignedIncidents() { return assignedIncidents; }
    public void setAssignedIncidents(List<IncidentResponseDto> assignedIncidents) { this.assignedIncidents = assignedIncidents; }
}
