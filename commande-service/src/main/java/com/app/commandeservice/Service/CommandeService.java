package com.app.commandeservice.Service;

import com.app.commandeservice.entity.Commande;
import com.app.commandeservice.entity.LigneCommande;
import com.app.commandeservice.Mapper.CommandeMapper;
import com.app.commandeservice.Repository.CommandeRepository;
import com.app.commandeservice.Repository.LigneCommandeRepository;
import com.app.commandeservice.Repository.ProduitRepository;
import com.app.commandeservice.dto.CommandeDTO;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CommandeService implements ICommandeService {

    private final CommandeRepository commandeRepository;
    private final ProduitRepository produitRepository;
    private final LigneCommandeRepository ligneCommandeRepository;
    private final CommandeMapper mapper;

    @Override
    public CommandeDTO addCommande(CommandeDTO dto) {
        Commande commande = mapper.toEntity(dto);

        // sauvegarde
        commande = commandeRepository.save(commande);

        // sauvegarder chaque ligne
        for (LigneCommande lc : commande.getLignes()) {
            lc.setCommande(commande);
            ligneCommandeRepository.save(lc);
        }

        return mapper.toDTO(commande);
    }

    @Override
    public List<CommandeDTO> getAllCommandes() {
        return mapper.toDTOList(commandeRepository.findAll());
    }

    @Override
    public CommandeDTO getCommandeById(int id) {
        return commandeRepository.findById(id)
                .map(mapper::toDTO)
                .orElse(null);
    }
}

