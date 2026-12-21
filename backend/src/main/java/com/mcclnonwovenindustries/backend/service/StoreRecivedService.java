package com.mcclnonwovenindustries.backend.service;

import com.mcclnonwovenindustries.backend.entity.StoreRecived;
import com.mcclnonwovenindustries.backend.repository.StoreRecivedRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StoreRecivedService {

    private final StoreRecievedRepository repository;

    public StoreRecivedService(StoreRecievedRepository repository) {
        this.repository = repository;
    }

    // Save
    public StoreRecived saveStoreRecived(StoreRecived storeRecived) {
        return repository.save(storeRecived);
    }

    // Get All
    public List<StoreRecived> getAllStoreRecived() {
        return repository.findAll();
    }

    // Get By ID
    public Optional<StoreRecived> getStoreRecivedById(Long id) {
        return repository.findById(id);
    }

    // Update
    public Optional<StoreRecived> updateStoreRecived(
            Long id, StoreRecived updatedDetails) {

        return repository.findById(id).map(existing -> {

            existing.setDate(updatedDetails.getDate());
            existing.setLocationArea(updatedDetails.getLocationArea());

            return repository.save(existing);
        });
    }

    // Delete
    public boolean deleteStoreRecived(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}
