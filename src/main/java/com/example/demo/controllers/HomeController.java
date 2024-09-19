package com.example.demo.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Repositories.HomeRepository;
import com.example.demo.entities.Home;

@RestController
@RequestMapping("/homes")
public class HomeController {

    @Autowired
    private HomeRepository homeRepository;

    // Create (POST)
    @PostMapping
    public ResponseEntity<String> saveHome(@RequestBody Home home) {
        Home savedHome = homeRepository.save(home);
        System.out.println("Saved Home:");
        System.out.println("locationName: " + savedHome.getLocationName());
        System.out.println("latitude: " + savedHome.getLatitude());
        System.out.println("longitude: " + savedHome.getLongitude());

        return ResponseEntity.ok("Home saved successfully");
    }

    // Read (GET) - Retrieve all homes
    @GetMapping
    public ResponseEntity<List<Home>> getAllHomes() {
        List<Home> homes = homeRepository.findAll();
        return new ResponseEntity<>(homes, HttpStatus.OK);
    }

    // Read (GET) - Retrieve a home by ID
    @GetMapping("/{id}")
    public ResponseEntity<Home> getHomeById(@PathVariable Long id) {
        Optional<Home> home = homeRepository.findById(id);
        return home.map(ResponseEntity::ok)
                   .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // Update (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<String> updateHome(@PathVariable Long id, @RequestBody Home updatedHome) {
        Optional<Home> existingHome = homeRepository.findById(id);

        if (existingHome.isPresent()) {
            Home home = existingHome.get();
            home.setLocationName(updatedHome.getLocationName());
            home.setLatitude(updatedHome.getLatitude());
            home.setLongitude(updatedHome.getLongitude());
            homeRepository.save(home);
            return ResponseEntity.ok("Home updated successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Home not found");
        }
    }

    // Delete (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteHome(@PathVariable Long id) {
        if (homeRepository.existsById(id)) {
            homeRepository.deleteById(id);
            return ResponseEntity.ok("Home deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Home not found");
        }
    }
}
