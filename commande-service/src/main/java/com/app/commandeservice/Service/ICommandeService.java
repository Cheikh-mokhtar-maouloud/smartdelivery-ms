package com.app.commandeservice.Service;

import com.app.commandeservice.dto.CommandeDTO;

import java.util.List;

public interface ICommandeService {

    CommandeDTO addCommande(CommandeDTO dto);

    List<CommandeDTO> getAllCommandes();

    CommandeDTO getCommandeById(int id);
}

