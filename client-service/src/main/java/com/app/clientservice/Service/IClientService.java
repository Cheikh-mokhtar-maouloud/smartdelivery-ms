package com.app.clientservice.Service;

import com.app.clientservice.entity.Client;  // ✅ Le BON import
import java.util.List;

public interface IClientService {

    Client addClient(Client client);

    List<Client> getAllClients();

    Client getClientById(int id);
}
