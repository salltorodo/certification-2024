package com.example.mototaxi.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.example.mototaxi.model.Trajet;
import com.example.mototaxi.repository.TrajetRepository;
import com.example.mototaxi.service.TrajetService;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/trajets")
public class TrajetController {

    private final TrajetRepository repo;
    private final TrajetService service;

    public TrajetController(TrajetRepository repo, TrajetService service) {
        this.repo = repo;
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Trajet t) {
        try {
            Trajet saved = service.creerTrajet(t);
            return ResponseEntity.ok(saved);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Trajet> getById(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Trajet> updateStatut(@PathVariable Long id, @RequestBody Trajet t) {
        return repo.findById(id).map(existing -> {
            existing.setStatut(t.getStatut());
            if ("termine".equalsIgnoreCase(t.getStatut())) {
                // release chauffeur
                if (existing.getChauffeur() != null) {
                    existing.getChauffeur().setDisponible(true);
                }
            }
            return ResponseEntity.ok(repo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/clients/{clientId}")
    public List<Trajet> getByClient(@PathVariable Long clientId) { return repo.findByClientId(clientId); }

    @GetMapping("/chauffeurs/{chauffeurId}")
    public List<Trajet> getByChauffeur(@PathVariable Long chauffeurId) { return repo.findByChauffeurId(chauffeurId); }

    @GetMapping
    public List<Trajet> listAll() { return repo.findAll(); }
}
