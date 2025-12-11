package com.app.livreurservice.Service;


import com.app.livreurservice.entity.Livreur;
import com.app.livreurservice.Repository.LivreurRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class LivreurService implements ILivreurService {

    private final LivreurRepository livreurRepository;

    @Override
    public Livreur addLivreur(Livreur livreur) {
        return livreurRepository.save(livreur);
    }

    @Override
    public List<Livreur> getAllLivreurs() {
        return livreurRepository.findAll();
    }

    @Override
    public Livreur getLivreurById(int id) {
        return livreurRepository.findById(id).orElse(null);
    }
}

