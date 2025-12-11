package com.app.livraisonservice.model;

import lombok.Data;

@Data
public class Livreur {
    private int id;
    private String nom;
    private String transport;
    private boolean disponible;
}

