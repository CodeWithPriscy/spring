package com.example.engineer.controller;

import com.example.engineer.dto.EngineerDashboardDto;
import com.example.engineer.dto.IncidentUpdateStatusDto;
import com.example.engineer.dto.IncidentResponseDto;
import com.example.engineer.service.EngineerDashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/engineer/dashboard")
public class EngineerDashboardController {

    @Autowired
    private EngineerDashboardService dashboardService;

    @GetMapping
   // @PreAuthorize("hasRole('ENGINEER')")
    public ResponseEntity<EngineerDashboardDto> getEngineerDashboardData() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String engineerEngId = (String) authentication.getPrincipal();

        EngineerDashboardDto dashboardData = dashboardService.getDashboardDataForEngineer(engineerEngId);
        return ResponseEntity.ok(dashboardData);
    }

    @PutMapping("/incidents/{incId}/status")
    //@PreAuthorize("hasRole('ENGINEER')")
    public ResponseEntity<IncidentResponseDto> updateIncidentStatus(@PathVariable String incId,
                                                                    @Valid @RequestBody IncidentUpdateStatusDto updateDto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String engineerEngId = (String) authentication.getPrincipal();

        IncidentResponseDto updatedIncident = dashboardService.updateIncidentStatus(
            engineerEngId, incId, updateDto.getStatus(), updateDto.getResolutionDescription()
        );
        return ResponseEntity.ok(updatedIncident);
    }
}
