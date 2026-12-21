
package com.mcclnonwovenindustries.backend.controller;

import com.mcclnonwovenindustries.backend.entity.LorryLoadingDetails;
import com.mcclnonwovenindustries.backend.service.LorryLoadingDetailsService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lorry-loading-details")
@CrossOrigin(origins = "*")
public class LorryLoadingDetailsController {

    private final LorryLoadingDetailsService service;

    public LorryLoadingDetailsController(
            LorryLoadingDetailsService service) {
        this.service = service;
    }

    // Save
    @PostMapping
    public ResponseEntity<LorryLoadingDetails> saveLorryLoadingDetails(
            @RequestBody LorryLoadingDetails details) {

        return ResponseEntity.ok(
                service.saveLorryLoadingDetails(details)
        );
    }

    // Get All
    @GetMapping
    public ResponseEntity<List<LorryLoadingDetails>>
            getAllLorryLoadingDetails() {

        return ResponseEntity.ok(
                service.getAllLorryLoadingDetails()
        );
    }

    // Get By ID
    @GetMapping("/{id}")
    public ResponseEntity<LorryLoadingDetails>
            getLorryLoadingDetailsById(@PathVariable Long id) {

        return service.getLorryLoadingDetailsById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<LorryLoadingDetails>
            updateLorryLoadingDetails(
                    @PathVariable Long id,
                    @RequestBody LorryLoadingDetails updatedDetails) {

        return service.updateLorryLoadingDetails(id, updatedDetails)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLorryLoadingDetails(
            @PathVariable Long id) {

        if (service.deleteLorryLoadingDetails(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
