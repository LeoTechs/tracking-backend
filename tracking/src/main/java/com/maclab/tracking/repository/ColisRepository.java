package com.maclab.tracking.repository;

import com.maclab.tracking.model.Colis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ColisRepository extends JpaRepository<Colis, Long> {
    
    Optional<Colis> findByNumeroSuivi(String numeroSuivi);
}