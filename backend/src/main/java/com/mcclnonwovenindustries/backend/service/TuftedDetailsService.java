package com.mcclnonwovenindustries.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.mcclnonwovenindustries.backend.entity.TuftedDetails;
import com.mcclnonwovenindustries.backend.repository.TuftedDetailsRepository;

@Service
public class TuftedDetailsService {
    private final TuftedDetailsRepository tuftedDetailsRepository;

    public TuftedDetailsService(
            TuftedDetailsRepository tuftedDetailsRepository) {
        this.tuftedDetailsRepository = tuftedDetailsRepository;
    }

    // Save Tufted Details
    public TuftedDetails saveTuftedDetails(TuftedDetails details) {
        return tuftedDetailsRepository.save(details);
    }

    // Get All Tufted Details
    public List<TuftedDetails> getAllTuftedDetails() {
        return tuftedDetailsRepository.findAll();
    }

    // Get Tufted Details By ID
    public Optional<TuftedDetails> getTuftedDetailsById(Long id) {
        return tuftedDetailsRepository.findById(id);
    }

     // Update Tufted Details
    public Optional<TuftedDetails> updateTuftedDetails(
            Long id, TuftedDetails details) {

        return tuftedDetailsRepository.findById(id)
                .map(existingDetails -> {

                    existingDetails.setDate(details.getDate());
                    existingDetails.setShift(details.getShift());
                    existingDetails.setMachineNo(details.getMachineNo());
                    existingDetails.setProduct(details.getProduct());
                    existingDetails.setShade(details.getShade());
                    existingDetails.setYGsm(details.getYGsm());
                    existingDetails.setWidth(details.getWidth());
                    existingDetails.setTMtr(details.getTMtr());
                    existingDetails.setTQty(details.getTQty());
                    existingDetails.setTotalTQty(details.getTotalTQty());

                    return tuftedDetailsRepository.save(existingDetails);
                });
    }



    // Delete Tufted Details
    public void deleteTuftedDetails(Long id) {
        tuftedDetailsRepository.deleteById(id);
    }
}
