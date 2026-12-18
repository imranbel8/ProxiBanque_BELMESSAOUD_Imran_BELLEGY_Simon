package com.example.proxibanque.adapter.out.memoire;

import com.example.proxibanque.application.port.out.CompteRepository;
import com.example.proxibanque.domain.Compte;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class CompteRepositoryMemoire implements CompteRepository {

    private final Map<String, Compte> comptes = new HashMap<>();

    @Override
    public Optional<Compte> trouver(String numero) {
        return Optional.ofNullable(comptes.get(numero));
    }

    @Override
    public List<Compte> trouverParTitulaire(UUID titulaire) {
        return comptes.values().stream()
                .filter(compte -> compte.titulaire().equals(titulaire))
                .toList();
    }

    @Override
    public void enregistrer(Compte compte) {
        comptes.put(compte.numero(), compte);
    }

    @Override
    public void supprimerParTitulaire(UUID titulaire) {
        comptes.values().removeIf(compte -> compte.titulaire().equals(titulaire));
    }
}
