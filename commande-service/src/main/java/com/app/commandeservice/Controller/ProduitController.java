package com.app.commandeservice.Controller;

import com.app.commandeservice.entity.Produit;
import com.app.commandeservice.Service.ProduitIService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produit")
@RequiredArgsConstructor
public class ProduitController {

    private final ProduitIService produitService;

    @PostMapping("/add")
    public Produit add(@RequestBody Produit produit) {
        return produitService.addProduit(produit);
    }

    @GetMapping("/all")
    public List<Produit> all() {
        return produitService.getAllProduits();
    }

    @GetMapping("/{id}")
    public Produit getById(@PathVariable int id) {
        return produitService.getProduitById(id);
    }
}
