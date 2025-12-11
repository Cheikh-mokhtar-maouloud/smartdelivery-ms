package com.app.livreurservice.Service;

import com.app.livreurservice.entity.Livreur;

import java.util.List;

public interface ILivreurService {

    Livreur addLivreur(Livreur livreur);

    List<Livreur> getAllLivreurs();

    Livreur getLivreurById(int id);
}

