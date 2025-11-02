package com.example.mototaxi.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.example.mototaxi.model.Chauffeur;
import com.example.mototaxi.repository.ChauffeurRepository;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/chauffeurs")
public class ChauffeurController {

    private final ChauffeurRepository repo;

    public ChauffeurController(ChauffeurRepository repo) { this.repo = repo; }

    @PostMapping
    public ResponseEntity<Chauffeur> add(@Valid @RequestBody Chauffeur c) {
        return ResponseEntity.ok(repo.save(c));
    }

    @GetMapping
    public List<Chauffeur> getAll() { return repo.findAll(); }

    @GetMapping("/disponibles")
    public List<Chauffeur> getDisponibles() { return repo.findByDisponibleTrue(); }

    @GetMapping("/{id}")
    public ResponseEntity<Chauffeur> getById(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Chauffeur> update(@PathVariable Long id, @Valid @RequestBody Chauffeur c) {
        return repo.findById(id).map(existing -> {
            c.setId(existing.getId());
            return ResponseEntity.ok(repo.save(c));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
