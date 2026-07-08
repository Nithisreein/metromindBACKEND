 package com.example.metromind.entity;

import org.springframework.beans.factory.annotation.Autowired;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class trafficzoneE {
  @Id
    @Min(value = 1, message = "Zone ID must be greater than 0")
@Max(value = 9999, message = "Zone ID is too large")
private int zoneId;

@NotBlank(message = "Zone name is required")
@Size(min = 3, max = 50, message = "Zone name must be 3 to 50 characters")
private String zoneName;

@NotBlank(message = "Zone code is required")
@Size(min = 3, max = 10, message = "Zone code must be 3 to 10 characters")
private String zoneCode;

@NotBlank(message = "District is required")
@Size(min = 3, max = 30, message = "District must be 3 to 30 characters")
private String district;

@NotBlank(message = "Congestion level is required")
@Size(min = 3, max = 20, message = "Congestion level must be 3 to 20 characters")
private String currentCongestionLevel;

@Min(value = 10, message = "Signal cycle must be at least 10")
@Max(value = 300, message = "Signal cycle must not exceed 300")
private int signalCycleSeconds;

    public trafficzoneE() {
        
    }

    public trafficzoneE(int zoneId, String zoneName, String zoneCode, String district, String currentCongestionLevel,
            int signalCycleSeconds) {
        this.zoneId = zoneId;
        this.zoneName = zoneName;
        this.zoneCode = zoneCode;
        this.district = district;
        this.currentCongestionLevel = currentCongestionLevel;
        this.signalCycleSeconds = signalCycleSeconds;
    }

    public int getZoneId() {
        return zoneId;
    }

    public void setZoneId(int zoneId) {
        this.zoneId = zoneId;
    }

    public String getZoneName() {
        return zoneName;
    }

    public void setZoneName(String zoneName) {
        this.zoneName = zoneName;
    }

    public String getZoneCode() {
        return zoneCode;
    }

    public void setZoneCode(String zoneCode) {
        this.zoneCode = zoneCode;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getCurrentCongestionLevel() {
        return currentCongestionLevel;
    }

    public void setCurrentCongestionLevel(String currentCongestionLevel) {
        this.currentCongestionLevel = currentCongestionLevel;
    }

    public int getSignalCycleSeconds() {
        return signalCycleSeconds;
    }

    public void setSignalCycleSeconds(int signalCycleSeconds) {
        this.signalCycleSeconds = signalCycleSeconds;
    }  
    

}
