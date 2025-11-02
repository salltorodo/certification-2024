package com.example.mototaxi.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.example.mototaxi.model.Client;
import com.example.mototaxi.repository.ClientRepository;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientRepository repo;
    public ClientController(ClientRepository repo) { this.repo = repo; }

    @PostMapping
    public ResponseEntity<Client> add(@Valid @RequestBody Client c) { return ResponseEntity.ok(repo.save(c)); }

    @GetMapping
    public List<Client> getAll() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Client> getById(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Client> update(@PathVariable Long id, @Valid @RequestBody Client c) {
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
