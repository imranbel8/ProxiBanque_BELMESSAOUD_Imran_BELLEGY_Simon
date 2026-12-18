package com.example.proxibanque.application.service;

import com.example.proxibanque.application.port.in.GererClient;
import com.example.proxibanque.application.port.out.ClientRepository;
import com.example.proxibanque.application.port.out.CompteRepository;
import com.example.proxibanque.application.port.out.PlacementRepository;
import com.example.proxibanque.domain.Client;

import java.util.Optional;
import java.util.UUID;

public class ClientService implements GererClient {
    ClientRepository clients;
    CompteRepository comptes;
    PlacementRepository placements;

    public ClientService(ClientRepository clients, CompteRepository comptes, PlacementRepository placements) {
        this.clients = clients;
        this.comptes = comptes;
        this.placements = placements;
    }

    @Override
    public void creer(Client client) throws Exception {
        if (client.id() == null) {
            throw new Exception("Erreur de création du client: l'identifiant est obligatoire.");
        }
        if (!clients.trouver(client.id()).isEmpty()) {
            throw new Exception("Erreur de création du client: ce client existe déjà.");
        }
        clients.enregistrer(client);
    }

    @Override
    public Client consulter(UUID id) throws Exception {
        Optional<Client> client = clients.trouver(id);
        if (client.isEmpty()) {
            throw new Exception("Erreur de recherche de client: ce client n'existe pas.");
        } else {
            return client.get();
        }
    }

    @Override
    public void modifier(Client client) throws Exception {
        consulter(client.id());
        clients.enregistrer(client);
    }

    @Override
    public void supprimer(UUID id) throws Exception {
        consulter(id);
        comptes.supprimerParTitulaire(id);
        placements.supprimerParTitulaire(id);
        clients.supprimer(id);
    }
}
