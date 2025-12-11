package com.app.livraisonservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Transient;
import com.app.livraisonservice.model.Commande;
import com.app.livraisonservice.model.Livreur;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Livraison {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private LocalDate dateLivraison;
    private String adresse;

    private int commandeId;
    private int livreurId;

    @Transient
    private Commande commande;

    @Transient
    private Livreur livreur;
}
