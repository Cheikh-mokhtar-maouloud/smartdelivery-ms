package com.app.commandeservice.Service;

import com.app.commandeservice.entity.Produit;
import com.app.commandeservice.Repository.ProduitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProduitService implements ProduitIService {

    private final ProduitRepository produitRepository;

    @Override
    public Produit addProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    @Override
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    @Override
    public Produit getProduitById(int id) {
        return produitRepository.findById(id).orElse(null);
    }
}

