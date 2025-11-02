package com.example.mototaxi.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.mototaxi.model.*;
import com.example.mototaxi.repository.*;
import java.util.Optional;

@Service
public class TrajetService {
    private final TrajetRepository trajetRepo;
    private final ChauffeurRepository chauffeurRepo;
    private final ClientRepository clientRepo;

    public TrajetService(TrajetRepository trajetRepo, ChauffeurRepository chauffeurRepo, ClientRepository clientRepo) {
        this.trajetRepo = trajetRepo;
        this.chauffeurRepo = chauffeurRepo;
        this.clientRepo = clientRepo;
    }

    @Transactional
    public Trajet creerTrajet(Trajet trajet) {
        Long idCh = trajet.getChauffeur().getId();
        Chauffeur chauffeur = chauffeurRepo.findById(idCh).orElseThrow(() -> new RuntimeException("Chauffeur non trouvé"));
        if (!chauffeur.isDisponible()) throw new RuntimeException("Le chauffeur n'est pas disponible");
        Long idCl = trajet.getClient().getId();
        Client client = clientRepo.findById(idCl).orElseThrow(() -> new RuntimeException("Client non trouvé"));
        trajet.setPrix(trajet.getDistance() * 500);
        chauffeur.setDisponible(false);
        chauffeurRepo.save(chauffeur);
        trajet.setChauffeur(chauffeur);
        trajet.setClient(client);
        return trajetRepo.save(trajet);
    }

    public Optional<Trajet> getById(Long id) { return trajetRepo.findById(id); }
}
