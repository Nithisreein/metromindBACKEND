
package com.example.metromind.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.metromind.entity.trafficincidentE;
import com.example.metromind.services.trafficincidentS;

import java.util.List;

@RestController
@CrossOrigin
public class trafficincidentC {

    @Autowired
    trafficincidentS ser6;

    
    @PostMapping("/incident/post")
    public trafficincidentE saveData(@RequestBody trafficincidentE data) {
        return ser6.saveData(data);
    }

    
    @GetMapping("/incident/get")
    public List<trafficincidentE> getData() {
        return ser6.getAllData();
    }

    
    @GetMapping("/incident/get/{id}")
    public ResponseEntity<?> getUserData(@PathVariable int id) {
        try {
            trafficincidentE data = ser6.getUserDetails(id);
            return ResponseEntity.ok(data);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("traffic incident not found");
        }
    }

    
    @PutMapping("/incident/get/{id}")
    public trafficincidentE updateData(@PathVariable int id,
                                       @RequestBody trafficincidentE data) {
        return ser6.updateDatabase(id, data);
    }

    
    @DeleteMapping("/incident/{id}")
    public ResponseEntity<?> getDeleteData(@PathVariable int id) {
        try {
            trafficincidentE deletedData = ser6.getDelete(id);
            return ResponseEntity.status(HttpStatus.OK).body(deletedData);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("traffic incident not found");
        }
    }
}