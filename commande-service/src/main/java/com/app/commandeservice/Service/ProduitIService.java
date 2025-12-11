package com.app.commandeservice.Service;

import com.app.commandeservice.entity.Produit;
import java.util.List;

public interface ProduitIService {

    Produit addProduit(Produit produit);

    List<Produit> getAllProduits();

    Produit getProduitById(int id);
}
