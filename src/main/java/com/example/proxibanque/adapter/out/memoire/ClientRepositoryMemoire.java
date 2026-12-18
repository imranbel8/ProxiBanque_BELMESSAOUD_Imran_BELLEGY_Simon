package com.example.proxibanque.adapter.out.memoire;

import com.example.proxibanque.application.port.out.ClientRepository;
import com.example.proxibanque.domain.Client;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ClientRepositoryMemoire implements ClientRepository {
    List<Client> clients = new ArrayList<>();
    @Override
    public Optional<Client> trouver(UUID id) {
        for (Client client : clients) {
            if (client.id().equals(id))
                return Optional.of(client);
        }
        return Optional.empty();
    }

    @Override
    public void enregistrer(Client client) {
        supprimer(client.id());
        clients.add(client);
    }

    @Override
    public void supprimer(UUID id) {
        clients.removeIf(client -> client.id().equals(id));
    }
}
