package com.app.clientservice.Controller;



import com.app.clientservice.entity.Client;
import com.app.clientservice.Service.IClientService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/client")
@RequiredArgsConstructor
public class ClientController {

    private final IClientService clientService;

    @PostMapping("/add")
    public Client add(@RequestBody Client client) {
        return clientService.addClient(client);
    }

    @GetMapping("/all")
    public List<Client> all() {
        return clientService.getAllClients();
    }

    @GetMapping("/{id}")
    public Client getById(@PathVariable int id) {
        return clientService.getClientById(id);
    }
}
