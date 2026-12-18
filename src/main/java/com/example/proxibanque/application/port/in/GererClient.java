package com.example.proxibanque.application.port.in;

import com.example.proxibanque.domain.Client;

import java.util.UUID;

public interface GererClient {

    void creer(Client client) throws Exception;

    Client consulter(UUID id) throws Exception;

    void modifier(Client client) throws Exception;

    void supprimer(UUID id) throws Exception;
}
