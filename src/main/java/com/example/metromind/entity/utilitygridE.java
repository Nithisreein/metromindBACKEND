package com.example.metromind.entity;

import org.springframework.beans.factory.annotation.Autowired;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class utilitygridE {
@Id
@Min(value = 1, message = "Grid ID must be greater than 0")
@Max(value = 9999, message = "Grid ID is too large")
private int gridId;

@NotBlank(message = "Grid name is required")
@Size(min = 3, max = 50, message = "Grid name must be 3 to 50 characters")
private String gridName;

@NotBlank(message = "Grid type is required")
@Size(min = 3, max = 30, message = "Grid type must be 3 to 30 characters")
private String gridType;

@NotBlank(message = "District is required")
@Size(min = 3, max = 30, message = "District must be 3 to 30 characters")
private String district;

@Min(value = 1, message = "Capacity must be greater than 0")
@Max(value = 100000, message = "Capacity is too large")
private int capacityUnits;

@Min(value = 0, message = "Current load cannot be negative")
@Max(value = 100000, message = "Current load is too large")
private int currentLoad;

@NotBlank(message = "Status is required")
@Size(min = 3, max = 20, message = "Status must be 3 to 20 characters")
private String status;
public utilitygridE() {
    
}
public utilitygridE(int gridId, String gridName, String gridType, String district, int capacityUnits, int currentLoad,
        String status) {
    this.gridId = gridId;
    this.gridName = gridName;
    this.gridType = gridType;
    this.district = district;
    this.capacityUnits = capacityUnits;
    this.currentLoad = currentLoad;
    this.status = status;
}
public int getGridId() {
    return gridId;
}
public void setGridId(int gridId) {
    this.gridId = gridId;
}
public String getGridName() {
    return gridName;
}
public void setGridName(String gridName) {
    this.gridName = gridName;
}
public String getGridType() {
    return gridType;
}
public void setGridType(String gridType) {
    this.gridType = gridType;
}
public String getDistrict() {
    return district;
}
public void setDistrict(String district) {
    this.district = district;
}
public int getCapacityUnits() {
    return capacityUnits;
}
public void setCapacityUnits(int capacityUnits) {
    this.capacityUnits = capacityUnits;
}
public int getCurrentLoad() {
    return currentLoad;
}
public void setCurrentLoad(int currentLoad) {
    this.currentLoad = currentLoad;
}
public String getStatus() {
    return status;
}
public void setStatus(String status) {
    this.status = status;
}

}
