package com.example.metromind.entity;

import org.springframework.beans.factory.annotation.Autowired;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class utilityoutageE {
@Id
@Min(value = 1, message = "Outage ID must be greater than 0")
@Max(value = 9999, message = "Outage ID is too large")
private int outageId;

@NotBlank(message = "Outage type is required")
@Size(min = 3, max = 30, message = "Outage type must be 3 to 30 characters")
private String outageType;

@NotBlank(message = "Affected area is required")
@Size(min = 3, max = 50, message = "Affected area must be 3 to 50 characters")
private String affectedArea;

@NotBlank(message = "Start time is required")
@Size(min = 5, max = 30, message = "Start time is invalid")
private String startTime;

@NotBlank(message = "Status is required")
@Size(min = 3, max = 20, message = "Status must be 3 to 20 characters")
private String status;

@NotBlank(message = "Severity is required")
@Size(min = 3, max = 20, message = "Severity must be 3 to 20 characters")
private String severity;
public utilityoutageE() {
    
}
public utilityoutageE(int outageId, String outageType, String affectedArea, String startTime, String status,
        String severity) {
    this.outageId = outageId;
    
    this.outageType = outageType;
    this.affectedArea = affectedArea;
    this.startTime = startTime;
    this.status = status;
    this.severity = severity;
}
public int getOutageId() {
    return outageId;
}
public void setOutageId(int outageId) {
    this.outageId = outageId;
}

public String getOutageType() {
    return outageType;
}
public void setOutageType(String outageType) {
    this.outageType = outageType;
}
public String getAffectedArea() {
    return affectedArea;
}
public void setAffectedArea(String affectedArea) {
    this.affectedArea = affectedArea;
}
public String getStartTime() {
    return startTime;
}
public void setStartTime(String startTime) {
    this.startTime = startTime;
}
public String getStatus() {
    return status;
}
public void setStatus(String status) {
    this.status = status;
}
public String getSeverity() {
    return severity;
}
public void setSeverity(String severity) {
    this.severity = severity;
}

    
}
