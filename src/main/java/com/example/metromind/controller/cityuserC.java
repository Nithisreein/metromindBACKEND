package com.example.metromind.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import com.example.metromind.entity.cityuserE;
import com.example.metromind.services.cityuserS;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/cityuser")
@CrossOrigin
public class cityuserC {

    @Autowired
    private cityuserS ser5;

    
    @PostMapping("/post")
   // @PreAuthorize("hasRole("admin")")onlu admin can use (more than one can give in hasrole)
    public ResponseEntity<cityuserE> saveData(@Valid @RequestBody cityuserE data) {

        cityuserE savedData = ser5.saveData(data);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedData);
    }

    
    @GetMapping("/get")
    public ResponseEntity<List<cityuserE>> getAllData() {

        List<cityuserE> users = ser5.getAllData();

        return ResponseEntity.ok(users);
    }

    
    @GetMapping("/get/{id}")
    public ResponseEntity<?> getUserData(@PathVariable int id) {

        try {

            cityuserE user = ser5.getUserDetails(id);

            return ResponseEntity.ok(user);

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("City User Not Found");
        }
    }

    
    @PutMapping("/put/{id}")
    public ResponseEntity<?> updateData(@PathVariable int id,
                                        @Valid @RequestBody cityuserE data) {

        try {

            cityuserE updatedUser = ser5.updateDatabase(id, data);

            return ResponseEntity.ok(updatedUser);

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("City User Not Found");
        }
    }

    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteData(@PathVariable int id) {

        try {

            cityuserE deletedUser = ser5.getDelete(id);

            return ResponseEntity.ok(deletedUser);

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("City User Not Found");
        }
    }

}