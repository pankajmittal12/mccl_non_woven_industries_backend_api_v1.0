
package com.mcclnonwovenindustries.backend.repository;

import com.mcclnonwovenindustries.backend.entity.LorryLoadingDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LorryLoadingDetailsRepository
        extends JpaRepository<LorryLoadingDetails, Long> {

}
