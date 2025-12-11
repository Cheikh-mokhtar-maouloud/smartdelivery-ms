package com.app.livraisonservice.Controller;


import com.app.livraisonservice.entity.Livraison;
import com.app.livraisonservice.Service.ILivraisonService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livraison")
@AllArgsConstructor
public class LivraisonController {

    private final ILivraisonService livraisonService;

    @PostMapping("/add")
    public Livraison add(@RequestBody Livraison livraison) {
        return livraisonService.addLivraison(livraison);
    }

    @GetMapping("/all")
    public List<Livraison> all() {
        return livraisonService.getAllLivraisons();
    }

    @GetMapping("/{id}")
    public Livraison getById(@PathVariable int id) {
        return livraisonService.getLivraisonById(id);
    }
}
