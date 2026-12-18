package com.example.proxibanque.application.port.in;

import com.example.proxibanque.domain.Compte;
import com.example.proxibanque.domain.TypeCompte;

import java.util.List;
import java.util.UUID;

public interface GererCompte {

    Compte ouvrir(UUID client, TypeCompte type, Double solde) throws Exception;

    List<Compte> consulter(UUID client) throws Exception;
}
