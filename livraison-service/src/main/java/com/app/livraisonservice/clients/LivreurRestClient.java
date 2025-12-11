package com.app.livraisonservice.clients;


import com.app.livraisonservice.model.Livreur;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "livreur-service")
public interface LivreurRestClient {

    @GetMapping("/api/livreur/{id}")
    Livreur getLivreurById(@PathVariable int id);
}
