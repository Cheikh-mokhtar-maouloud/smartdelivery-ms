package com.app.livraisonservice.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Commande {
    private int id;
    private LocalDateTime dateCommande;
    private double montant;
    private String statut;
    private int clientId;
}

