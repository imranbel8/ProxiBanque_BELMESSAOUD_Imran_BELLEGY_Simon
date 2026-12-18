package com.example.proxibanque.domain;

import java.util.List;
import java.util.UUID;

public record Patrimoine(List<Compte> comptes, List<Placement> placements) {
    public static final Double SEUIL = 500000.;

    public Patrimoine(List<Compte> comptes, List<Placement> placements) {
        this.comptes = comptes;
        this.placements = placements;
    }

    public Double total() {
        Double sum = 0.;
        for (Compte compte : comptes) {
            sum += compte.solde();
        }
        for (Placement placement : placements) {
            sum += placement.montant();
        }
        return sum;
    }

    public boolean estFortune() {
        return total() > SEUIL;
    }
}
