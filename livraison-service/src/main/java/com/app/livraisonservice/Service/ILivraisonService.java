package com.app.livraisonservice.Service;



import com.app.livraisonservice.entity.Livraison;

import java.util.List;

public interface ILivraisonService {

    Livraison addLivraison(Livraison livraison);

    List<Livraison> getAllLivraisons();

    Livraison getLivraisonById(int id);
}

