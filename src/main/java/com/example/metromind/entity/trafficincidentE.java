package com.example.metromind.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class trafficincidentE {
    @Id
   @Min(value = 1, message = "Incident ID must be greater than 0")
@Max(value = 99999, message = "Incident ID is too large")
private int incidentId;

@NotBlank(message = "Title is required")
@Size(min = 3, max = 100, message = "Title must be 3 to 100 characters")
private String title;

@NotBlank(message = "Incident type is required")
@Size(min = 3, max = 30, message = "Incident type must be 3 to 30 characters")
private String incidentType;

@NotBlank(message = "Severity is required")
@Size(min = 3, max = 20, message = "Severity must be 3 to 20 characters")
private String severity;

@NotBlank(message = "Status is required")
@Size(min = 3, max = 20, message = "Status must be 3 to 20 characters")
private String status;

@Min(value = 1, message = "Zone ID must be greater than 0")
@Max(value = 9999, message = "Zone ID is too large")
private int zoneId;

@NotBlank(message = "Reported time is required")
@Size(min = 10, max = 30, message = "Reported time is invalid")
private String reportedAt;

@NotBlank(message = "Reporter name is required")
@Size(min = 3, max = 50, message = "Reporter name must be 3 to 50 characters")
private String reportedBy;
    public trafficincidentE() {
        
    }

    public trafficincidentE(int incidentId, String title, String incidentType, String severity, String status,
            int zoneId, String reportedAt, String reportedBy) {
        this.incidentId = incidentId;
        this.title = title;
        this.incidentType = incidentType;
        this.severity = severity;
        this.status = status;
        this.zoneId = zoneId;
        this.reportedAt = reportedAt;
        this.reportedBy = reportedBy;
    }

    public int getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(int incidentId) {
        this.incidentId = incidentId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIncidentType() {
        return incidentType;
    }

    public void setIncidentType(String incidentType) {
        this.incidentType = incidentType;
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

    public int getZoneId() {
        return zoneId;
    }

    public void setZoneId(int zoneId) {
        this.zoneId = zoneId;
    }

    public String getReportedAt() {
        return reportedAt;
    }

    public void setReportedAt(String reportedAt) {
        this.reportedAt = reportedAt;
    }

    public String  getReportedBy() {
        return reportedBy;
    }

    public void setReportedBy(String reportedBy) {
        this.reportedBy = reportedBy;
    } 
    
}
