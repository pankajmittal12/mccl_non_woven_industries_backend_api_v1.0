package com.mcclnonwovenindustries.backend.controller;

import com.mcclnonwovenindustries.backend.entity.StoreRecived;
import com.mcclnonwovenindustries.backend.service.StoreRecievedService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/store-recived")
public class StoreRecivedController {

    private final StoreRecievedService service;

    public StoreRecivedController(StoreRecievedService service) {
        this.service = service;
    }

    // Save
    @PostMapping
    public ResponseEntity<StoreRecievedService> saveStoreRecived(
            @RequestBody StoreRecievedService storeRecived) {

        return ResponseEntity.ok(
                service.saveStoreRecived(storeRecived)
        );
    }

    // Get All
    @GetMapping
    public ResponseEntity<List<StoreRecievedService>> getAllStoreRecived() {

        return ResponseEntity.ok(
                service.getAllStoreRecived()
        );
    }

    // Get By ID
    @GetMapping("/{id}")
    public ResponseEntity<StoreRecievedService> getStoreRecivedById(
            @PathVariable Long id) {

        return service.getStoreRecivedById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<StoreRecievedService> updateStoreRecived(
            @PathVariable Long id,
            @RequestBody StoreRecived updatedDetails) {

        return service.updateStoreRecived(id, updatedDetails)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStoreRecived(
            @PathVariable Long id) {

        if (service.deleteStoreRecived(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
