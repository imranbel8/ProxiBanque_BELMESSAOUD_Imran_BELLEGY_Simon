package com.example.proxibanque.application.service;

import com.example.proxibanque.application.port.in.GererCompte;
import com.example.proxibanque.application.port.out.ClientRepository;
import com.example.proxibanque.application.port.out.CompteRepository;
import com.example.proxibanque.domain.Compte;
import com.example.proxibanque.domain.CompteCourant;
import com.example.proxibanque.domain.CompteEpargne;
import com.example.proxibanque.domain.TypeCompte;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class CompteService implements GererCompte {

    private final ClientRepository clients;
    private final CompteRepository comptes;

    public CompteService(ClientRepository clients, CompteRepository comptes) {
        this.clients = clients;
        this.comptes = comptes;
    }

    @Override
    public Compte ouvrir(UUID client, TypeCompte type, Double solde) throws Exception {
        if (type == null || solde == null || !Double.isFinite(solde) || solde < 0) {
            throw new Exception("Ouverture de compte invalide.");
        }
        List<Compte> existants = consulter(client);
        String numero = UUID.randomUUID().toString();
        Compte compte = switch (type) {
            case COURANT -> new CompteCourant(numero, client, solde, LocalDate.now());
            case EPARGNE -> new CompteEpargne(numero, client, solde, LocalDate.now());
        };
        for (Compte existant : existants) {
            if (existant.getClass() == compte.getClass()) {
                throw new Exception("Le client possède déjà ce type de compte.");
            }
        }
        comptes.enregistrer(compte);
        return compte;
    }

    @Override
    public List<Compte> consulter(UUID client) throws Exception {
        if (clients.trouver(client).isEmpty()) {
            throw new Exception("Client introuvable.");
        }
        return comptes.trouverParTitulaire(client);
    }
}
