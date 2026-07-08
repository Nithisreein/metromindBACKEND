package com.example.metromind.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.metromind.entity.utilityoutageE;
import com.example.metromind.services.utilityoutageS;

import java.util.List;

@RestController
@CrossOrigin
public class utilityoutageC {

    @Autowired
    utilityoutageS ser4;

    
    @PostMapping("/outage/post")
    public utilityoutageE saveData(@RequestBody utilityoutageE data) {
        return ser4.saveData(data);
    }

    
    @GetMapping("/outage/get")
    public List<utilityoutageE> getData() {
        return ser4.getAllData();
    }

    
    @GetMapping("/outage/get/{id}")
    public ResponseEntity<?> getUserData(@PathVariable int id) {
        try {
            utilityoutageE data = ser4.getUserDetails(id);
            return ResponseEntity.ok(data);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("utility outage not found");
        }
    }

    
    @PutMapping("/outage/get/{id}")
    public utilityoutageE updateData(@PathVariable int id,
                                     @RequestBody utilityoutageE data) {
        return ser4.updateDatabase(id, data);
    }

    
    @DeleteMapping("/outage/{id}")
    public ResponseEntity<?> getDeleteData(@PathVariable int id) {
        try {
            utilityoutageE deletedData = ser4.getDelete(id);
            return ResponseEntity.status(HttpStatus.OK).body(deletedData);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("utility outage not found");
        }
    }
}

