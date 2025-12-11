package com.app.livraisonservice.Service;

import com.app.livraisonservice.entity.Livraison;
import com.app.livraisonservice.Repository.LivraisonRepository;
import com.app.livraisonservice.clients.CommandeRestClient;
import com.app.livraisonservice.clients.LivreurRestClient;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class LivraisonService implements ILivraisonService {

    private final LivraisonRepository livraisonRepository;
    private final CommandeRestClient commandeRestClient;
    private final LivreurRestClient livreurRestClient;

    @Override
    public Livraison addLivraison(Livraison livraison) {
        return livraisonRepository.save(livraison);
    }

    @Override
    public List<Livraison> getAllLivraisons() {
        List<Livraison> livraisons = livraisonRepository.findAll();

        // enrichir chaque livraison
        livraisons.forEach(l -> {
            l.setCommande(commandeRestClient.getCommandeById(l.getCommandeId()));
            l.setLivreur(livreurRestClient.getLivreurById(l.getLivreurId()));
        });

        return livraisons;
    }

    @Override
    public Livraison getLivraisonById(int id) {
        Livraison livraison = livraisonRepository.findById(id).orElse(null);

        if (livraison != null) {
            livraison.setCommande(commandeRestClient.getCommandeById(livraison.getCommandeId()));
            livraison.setLivreur(livreurRestClient.getLivreurById(livraison.getLivreurId()));
        }

        return livraison;
    }
}
