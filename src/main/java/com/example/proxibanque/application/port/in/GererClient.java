package com.example.proxibanque.application.port.in;

import com.example.proxibanque.domain.Client;

import java.util.UUID;

public interface GererClient {

    void creer(Client client);

    Client consulter(UUID id);

    void modifier(Client client);

    void supprimer(UUID id);
}
