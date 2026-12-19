package com.mcclnonwovenindustries.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mcclnonwovenindustries.backend.entity.PPrintDetails;

@Repository 
public interface PPrintDetailsRespository extends JpaRepository<PPrintDetails, Long> {
    public Optional<PPrintDetails> updatePPrintDetails(
        Long id,
        PPrintDetails updatedDetails) {

    return repository.findById(id).map(existing -> {

        existing.setProductionDate(updatedDetails.getProductionDate());
        existing.setShift(updatedDetails.getShift());
        existing.setMsNo(updatedDetails.getMsNo());
        existing.setProduct(updatedDetails.getProduct());
        existing.setDNo(updatedDetails.getDNo());
        existing.setGsm(updatedDetails.getGsm());
        existing.setWidth(updatedDetails.getWidth());
        existing.setRmtr(updatedDetails.getRmtr());
        existing.setRollQty(updatedDetails.getRollQty());
        existing.setTotalRollQty(updatedDetails.getTotalRollQty());

        return repository.save(existing);
    });
}
}
