package com.mcclnonwovenindustries.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.mcclnonwovenindustries.backend.entity.ChemicalBatchDetails;
import com.mcclnonwovenindustries.backend.repository.ChemicalBatchDetailsRepositiory;

@Service 
public class ChemicalBatchDetailsService {
     private final ChemicalBatchDetailsRepositiory repository;

    public ChemicalBatchDetailsService(
            ChemicalBatchDetailsRepositiory repository) {
        this.repository = repository;
    }

    // Save Chemical Batch Details
    public ChemicalBatchDetails saveChemicalBatchDetails(
            ChemicalBatchDetails details) {
        return repository.save(details);
    }

    // Get All Chemical Batch Details
    public List<ChemicalBatchDetails> getAllChemicalBatchDetails() {
        return repository.findAll();
    }

    // Get Chemical Batch Details By ID
    public Optional<ChemicalBatchDetails> getChemicalBatchDetailsById(
            Long id) {
        return repository.findById(id);
    }

     
public Optional<ChemicalBatchDetails> updateChemicalBatchDetails(
        Long id,
        ChemicalBatchDetails updatedDetails) {

    return repository.findById(id).map(existing -> {

        existing.setProductionDate(updatedDetails.getProductionDate());
        existing.setShift(updatedDetails.getShift());
        existing.setMachineNo(updatedDetails.getMachineNo());

        existing.setHardBinder(updatedDetails.getHardBinder());
        existing.setSoftBinder(updatedDetails.getSoftBinder());
        existing.setDolomite(updatedDetails.getDolomite());
        existing.setChinaCly(updatedDetails.getChinaCly());
        existing.setSls(updatedDetails.getSls());
        existing.setThick(updatedDetails.getThick());
        existing.setDsp(updatedDetails.getDsp());
        existing.setPigment(updatedDetails.getPigment());

        return repository.save(existing);
    });
}

    // Delete Chemical Batch Details
    public void deleteChemicalBatchDetails(Long id) {
        repository.deleteById(id);
    }
}
