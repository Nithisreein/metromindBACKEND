
package com.example.metromind.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.metromind.entity.trafficzoneE;
import com.example.metromind.services.trafficzoneS;

import java.util.List;

@RestController
@CrossOrigin
public class trafficzoneC {

    @Autowired
    trafficzoneS ser2;

    
    @PostMapping("/trf/post")
    public trafficzoneE saveData(@RequestBody trafficzoneE data) {
        return ser2.saveData(data);
    }

    
    @GetMapping("/trf/get")
    public List<trafficzoneE> getData() {
        return ser2.getAllData();
    }

    
    @GetMapping("/trf/get/{id}")
    public ResponseEntity<?> getUserData(@PathVariable int id) {
        try {
            trafficzoneE data = ser2.getUserDetails(id);
            return ResponseEntity.ok(data);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("traffic zone not found");
        }
    }

    
    
    @PutMapping("/trf/get/{id}")
    public trafficzoneE updateData(@PathVariable int id,
                                   @RequestBody trafficzoneE data) {
        return ser2.updateDatabase(id, data);
    }

    
    @DeleteMapping("/trf/{id}")
    public ResponseEntity<?> getDeleteData(@PathVariable int id) {
        try {
            trafficzoneE deletedData = ser2.getDelete(id);
            return ResponseEntity.status(HttpStatus.OK).body(deletedData);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("traffic zone not found");
        }
    }
}