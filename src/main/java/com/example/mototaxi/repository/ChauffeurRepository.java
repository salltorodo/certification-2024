package com.example.mototaxi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.mototaxi.model.Chauffeur;
import java.util.List;

public interface ChauffeurRepository extends JpaRepository<Chauffeur, Long> {
    List<Chauffeur> findByDisponibleTrue();
}
