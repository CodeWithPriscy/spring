package com.example.admin.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AdminIncidentDto {

    private String incId;
    private String region;
    private String area;
    private LocalDateTime startTime;
    private String severity;
    private String status;
    @JsonProperty("assigned_engineer_id")
    private String assignedEngineerId; // This is a new field to display the engineer's name

    // Getters and Setters
    public String getIncId() {
        return incId;
    }
    public void setIncId(String incId) {
        this.incId = incId;
    }
    public String getRegion() {
        return region;
    }
    public void setRegion(String region) {
        this.region = region;
    }
    public String getArea() {
        return area;
    }
    public void setArea(String area) {
        this.area = area;
    }
    public LocalDateTime getStartTime() {
        return startTime;
    }
    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }
    public String getSeverity() {
        return severity;
    }
    public void setSeverity(String severity) {
        this.severity = severity;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getAssignedEngineerId() {
        return assignedEngineerId;
    }
    public void setAssignedEngineerId(String assignedEngineerId) {
        this.assignedEngineerId = assignedEngineerId;
    }
}