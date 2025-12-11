package com.app.commandeservice.Controller;

import com.app.commandeservice.Service.ICommandeService;
import com.app.commandeservice.dto.CommandeDTO;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/commande")
@AllArgsConstructor
public class CommandeController {

    private final ICommandeService commandeService;

    @PostMapping("/add")
    public CommandeDTO add(@RequestBody CommandeDTO dto) {
        return commandeService.addCommande(dto);
    }

    @GetMapping("/all")
    public List<CommandeDTO> all() {
        return commandeService.getAllCommandes();
    }

    @GetMapping("/{id}")
    public CommandeDTO get(@PathVariable int id) {
        return commandeService.getCommandeById(id);
    }
}

