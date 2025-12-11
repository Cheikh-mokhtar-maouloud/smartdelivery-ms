package com.app.livraisonservice.Repository;


import com.app.livraisonservice.entity.Livraison;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivraisonRepository extends JpaRepository<Livraison, Integer> {
}

