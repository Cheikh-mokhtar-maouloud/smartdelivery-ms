package com.app.commandeservice.Mapper;

import com.app.commandeservice.entity.Commande;
import com.app.commandeservice.entity.LigneCommande;
import com.app.commandeservice.entity.Produit;
import com.app.commandeservice.dto.CommandeDTO;
import com.app.commandeservice.dto.LigneCommandeDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class CommandeMapper {

    public Commande toEntity(CommandeDTO dto) {
        Commande c = new Commande();
        c.setId(dto.getId());
        c.setMontant(dto.getMontant());
        c.setStatut(dto.getStatut());
        c.setClientId(dto.getClientId());
        c.setDateCommande(LocalDateTime.parse(dto.getDateCommande()));

        List<LigneCommande> lignes = new ArrayList<>();
        for (LigneCommandeDTO lcd : dto.getLignes()) {
            LigneCommande lc = new LigneCommande();
            lc.setQuantite(lcd.getQuantite());
            Produit p = new Produit();
            p.setId(lcd.getProduitId());
            lc.setProduit(p);

            lignes.add(lc);
        }
        c.setLignes(lignes);

        return c;
    }

    public CommandeDTO toDTO(Commande c) {

        List<LigneCommandeDTO> lignes = c.getLignes().stream()
                .map(lc -> new LigneCommandeDTO(
                        lc.getProduit().getId(),
                        lc.getQuantite()
                ))
                .toList();

        return new CommandeDTO(
                c.getId(),
                c.getDateCommande().toString(),
                c.getMontant(),
                c.getStatut(),
                c.getClientId(),
                lignes,
                null
        );
    }


    public List<CommandeDTO> toDTOList(List<Commande> commandes) {
        return commandes.stream()
                .map(this::toDTO)
                .toList();
    }
}
