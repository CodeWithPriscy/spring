package com.example.admin.controller;

import com.example.admin.model.AdminIncidentDto;
import com.example.admin.service.AdminDashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/dashboard")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminDashboardController {

    private final AdminDashboardService adminDashboardService;

    public AdminDashboardController(AdminDashboardService adminDashboardService) {
        this.adminDashboardService = adminDashboardService;
    }
 
    @GetMapping("/today-incidents")
    public ResponseEntity<List<AdminIncidentDto>> getTodayIncidents() {
        List<AdminIncidentDto> incidents = adminDashboardService.getTodayIncidents();
        return ResponseEntity.ok(incidents);
    }

    @GetMapping("/pending-incidents")
    public ResponseEntity<List<AdminIncidentDto>> getPendingIncidents() {
        List<AdminIncidentDto> incidents = adminDashboardService.getPendingIncidentsLast7Days();
        return ResponseEntity.ok(incidents);
    }
}
