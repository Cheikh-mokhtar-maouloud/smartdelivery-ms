package com.app.commandeservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommandeDTO {

    private int id;
    private String dateCommande;
    private double montant;
    private String statut;

    private int clientId;

    private List<LigneCommandeDTO> lignes;

    private ClientDTO client; // rempli via Feign
}

