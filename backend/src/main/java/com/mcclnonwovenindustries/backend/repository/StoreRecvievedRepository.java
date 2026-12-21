package com.mcclnonwovenindustries.backend.repository;

import com.mcclnonwovenindustries.backend.entity.StoreRecived;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StoreRecivedRepository extends JpaRepository<StoreRecived, Long> {

}
