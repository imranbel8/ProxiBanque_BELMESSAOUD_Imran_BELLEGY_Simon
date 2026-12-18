package com.example.proxibanque.application.port.out;

import com.example.proxibanque.domain.Client;

import java.util.Optional;
import java.util.UUID;

public interface ClientRepository {

    Optional<Client> trouver(UUID id);

    void enregistrer(Client client);

    void supprimer(UUID id);
}
