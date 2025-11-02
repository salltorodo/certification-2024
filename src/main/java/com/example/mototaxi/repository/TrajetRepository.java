package com.example.mototaxi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.mototaxi.model.Trajet;
import java.util.List;

public interface TrajetRepository extends JpaRepository<Trajet, Long> {
    List<Trajet> findByClientId(Long clientId);
    List<Trajet> findByChauffeurId(Long chauffeurId);
}
