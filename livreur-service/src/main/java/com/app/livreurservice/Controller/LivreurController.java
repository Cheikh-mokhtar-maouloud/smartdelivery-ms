package com.app.livreurservice.Controller;

import com.app.livreurservice.entity.Livreur;
import com.app.livreurservice.Service.ILivreurService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livreur")
@RequiredArgsConstructor
public class LivreurController {

    private final ILivreurService livreurService;

    @PostMapping("/add")
    public Livreur add(@RequestBody Livreur livreur) {
        return livreurService.addLivreur(livreur);
    }

    @GetMapping("/all")
    public List<Livreur> all() {
        return livreurService.getAllLivreurs();
    }

    @GetMapping("/{id}")
    public Livreur getById(@PathVariable int id) {
        return livreurService.getLivreurById(id);
    }
}
