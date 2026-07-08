package com.example.metromind.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class cityuserE {
@Id
@Min(value = 1, message = "User ID must be at least 1")
@Max(value = 999999, message = "User ID must not exceed 999999")
private int userId; 
@NotBlank(message = "Username is required")
@Size(min = 3, max = 20, message = "Username must be between 3 and 20 characters")
private String username; 

@NotBlank(message = "Password is required")
@Size(min = 8, max = 255, message = "Password must be between 8 and 255 characters")
private String passwordHash; 
@NotBlank(message = "Role is required")
@Size(min = 3, max = 20, message = "Role must be between 3 and 20 characters")
private String role; 
@NotBlank(message = "Full name is required")
@Size(min = 3, max = 50, message = "Full name must be between 3 and 50 characters")
private String fullName; 
@NotBlank(message = "District is required")
@Size(min = 3, max = 30, message = "District must be between 3 and 30 characters")
private String district; 
@NotBlank(message = "Badge number is required")
@Size(min = 4, max = 20, message = "Badge number must be between 4 and 20 characters")
private String badgeNumber; 

public cityuserE() {
   
}
    

public cityuserE(int userId, String username, String passwordHash, String role, String fullName, String district,
        String badgeNumber)
    {
    this.userId = userId;
    this.username = username;
    this.passwordHash = passwordHash;
    this.role = role;
    this.fullName = fullName;
    this.district = district;
    this.badgeNumber = badgeNumber;
   
} 


public int getUserId() {
    return userId;
}


public void setUserId(int userId) {
    this.userId = userId;
}


public String getUsername() {
    return username;
}


public void setUsername(String username) {
    this.username = username;
}


public String getPasswordHash() {
    return passwordHash;
}


public void setPasswordHash(String passwordHash) {
    this.passwordHash = passwordHash;
}


public String getRole() {
    return role;
}


public void setRole(String role) {
    this.role = role;
}


public String getFullName() {
    return fullName;
}


public void setFullName(String fullName) {
    this.fullName = fullName;
}


public String getDistrict() {
    return district;
}


public void setDistrict(String district) {
    this.district = district;
}


public String getBadgeNumber() {
    return badgeNumber;
}


public void setBadgeNumber(String badgeNumber) {
    this.badgeNumber = badgeNumber;
}






}
