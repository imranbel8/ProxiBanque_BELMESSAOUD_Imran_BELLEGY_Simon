package com.example.proxibanque.application.port.out;

import com.example.proxibanque.domain.Compte;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CompteRepository {

    Optional<Compte> trouver(String numero);

    List<Compte> trouverParTitulaire(UUID titulaire);

    void enregistrer(Compte compte);

    void supprimerParTitulaire(UUID titulaire);
}
