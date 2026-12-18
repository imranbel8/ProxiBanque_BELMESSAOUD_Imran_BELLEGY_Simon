package com.example.proxibanque.application.port.in;

import com.example.proxibanque.domain.Compte;
import com.example.proxibanque.domain.TypeCompte;

import java.util.UUID;

public interface OuvrirCompte {

    Compte ouvrir(UUID client, TypeCompte type, Double solde) throws Exception;
}
