package com.example.mototaxi.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Trajet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Chauffeur chauffeur;

    @ManyToOne
    private Client client;

    private String pointDepart;
    private String pointArrivee;
    private double distance;
    private double prix;
    private String statut = "en attente";
}
