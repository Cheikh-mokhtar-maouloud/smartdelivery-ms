package com.app.livraisonservice.clients;


import com.app.livraisonservice.model.Commande;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "commande-service")
public interface CommandeRestClient {

    @GetMapping("/api/commande/{id}")
    Commande getCommandeById(@PathVariable int id);
}

