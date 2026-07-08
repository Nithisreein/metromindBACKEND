package com.example.metromind.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.metromind.entity.utilitygridE;
import com.example.metromind.services.utilitygridS;

import java.util.List;

@RestController
@CrossOrigin
public class utilitygridC {

    @Autowired
    utilitygridS ser3;

    
    
    @PostMapping("/grid/post")
    public utilitygridE saveData(@RequestBody utilitygridE data) {
        return ser3.saveData(data);
    }

    
    
    @GetMapping("/grid/get")
    public List<utilitygridE> getData() {
        return ser3.getAllData();
    }

    

    @GetMapping("/grid/get/{id}")
    public ResponseEntity<?> getUserData(@PathVariable int id) {
        try {
            utilitygridE data = ser3.getUserDetails(id);
            return ResponseEntity.ok(data);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("utility grid not found");
        }
    }

   
    @PutMapping("/grid/get/{id}")
    public utilitygridE updateData(@PathVariable int id,
                                    @RequestBody utilitygridE data) {
        return ser3.updateDatabase(id, data);
    }

    
    @DeleteMapping("/grid/{id}")
    public ResponseEntity<?> getDeleteData(@PathVariable int id) {
        try {
            utilitygridE deletedData = ser3.getDelete(id);
            return ResponseEntity.status(HttpStatus.OK).body(deletedData);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("utility grid not found");
        }
    }
}


