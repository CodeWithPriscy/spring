package com.example.engineer.dto;
/**
 * DTO to represent EngineerMappingModel data fetched from the incident_management microservice.
 * This mirrors the local engineer model in incident_management.
 */
public class EngineerMappingResponseDto {
    private String engId; // Corresponds to EngineerMappingModel.engId
    private String engineerName;
    private String region;
    private String areas; // Areas as a single String
    private String email;

    // --- Getters and Setters ---
    public String getEngId() { return engId; }
    public void setEngId(String engId) { this.engId = engId; }
    public String getEngineerName() { return engineerName; }
    public void setEngineerName(String engineerName) { this.engineerName = engineerName; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public String getAreas() { return areas; }
    public void setAreas(String areas) { this.areas = areas; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
