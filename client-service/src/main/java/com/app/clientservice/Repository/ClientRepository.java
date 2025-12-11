package com.app.clientservice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.app.clientservice.entity.Client;
public interface ClientRepository extends JpaRepository<Client, Integer> {
}

