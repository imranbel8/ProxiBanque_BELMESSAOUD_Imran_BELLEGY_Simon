package com.example.proxibanque.application.service;

import com.example.proxibanque.application.port.in.EffectuerVirement;
import com.example.proxibanque.application.port.out.CompteRepository;
import com.example.proxibanque.domain.Compte;

import java.util.Objects;

public class VirementService implements EffectuerVirement {

    private final CompteRepository comptes;

    public VirementService(CompteRepository comptes) {
        this.comptes = comptes;
    }

    @Override
    public void virer(String source, String destination, Double montant) throws Exception {
        if (source == null || destination == null || montant == null || !Double.isFinite(montant)
                || montant <= 0 || Objects.equals(source, destination)) {
            throw new Exception("Virement invalide.");
        }

        Compte compteSource = charger(source);
        Compte compteDestination = charger(destination);
        Compte debite = compteSource.debiter(montant);
        Compte credite = compteDestination.crediter(montant);

        comptes.enregistrer(debite);
        comptes.enregistrer(credite);
    }

    private Compte charger(String numero) throws Exception {
        return comptes.trouver(numero)
                .orElseThrow(() -> new Exception("Compte introuvable : " + numero));
    }
}
