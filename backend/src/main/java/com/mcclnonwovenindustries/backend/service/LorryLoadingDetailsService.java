
package com.mcclnonwovenindustries.backend.service;

import com.mcclnonwovenindustries.backend.entity.LorryLoadingDetails;
import com.mcclnonwovenindustries.backend.repository.LorryLoadingDetailsRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LorryLoadingDetailsService {

    private final LorryLoadingDetailsRepository repository;

    public LorryLoadingDetailsService(
            LorryLoadingDetailsRepository repository) {
        this.repository = repository;
    }

    // Save
    public LorryLoadingDetails saveLorryLoadingDetails(
            LorryLoadingDetails details) {
        return repository.save(details);
    }

    // Get All
    public List<LorryLoadingDetails> getAllLorryLoadingDetails() {
        return repository.findAll();
    }

    // Get By ID
    public Optional<LorryLoadingDetails> getLorryLoadingDetailsById(
            Long id) {
        return repository.findById(id);
    }

    // Update
    public Optional<LorryLoadingDetails> updateLorryLoadingDetails(
            Long id, LorryLoadingDetails updatedDetails) {

        return repository.findById(id).map(existing -> {

            existing.setSr(updatedDetails.getSr());
            existing.setUnit(updatedDetails.getUnit());
            existing.setPartyName(updatedDetails.getPartyName());
            existing.setVehicleName(updatedDetails.getVehicleName());
            existing.setInTime(updatedDetails.getInTime());
            existing.setOutTime(updatedDetails.getOutTime());
            existing.setMaterial(updatedDetails.getMaterial());
            existing.setColor(updatedDetails.getColor());
            existing.setWidth(updatedDetails.getWidth());
            existing.setLength(updatedDetails.getLength());
            existing.setQnty(updatedDetails.getQnty());
            existing.setLoadingBy(updatedDetails.getLoadingBy());
            existing.setPendingStatusReason(
                    updatedDetails.getPendingStatusReason()
            );

            return repository.save(existing);
        });
    }

    // Delete
    public boolean deleteLorryLoadingDetails(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}
