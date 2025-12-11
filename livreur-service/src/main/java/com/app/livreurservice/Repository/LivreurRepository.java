package com.app.livreurservice.Repository;


import com.app.livreurservice.entity.Livreur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivreurRepository extends JpaRepository<Livreur, Integer> {
}

