package com.example.proxibanque.domain;

import java.time.LocalDate;
import java.util.UUID;

public record CompteEpargne(String numero, UUID titulaire, Double solde, LocalDate dateOuverture,
                            Double tauxRemuneration) implements Compte {

    public static final Double TAUX_PAR_DEFAUT = 0.03;

    @Override
    public CompteEpargne crediter(Double montant) throws Exception {
        if (montant == null || !Double.isFinite(montant) || montant <= 0) {
            throw new Exception("Le montant doit être positif.");
        }
        return new CompteEpargne(numero, titulaire, solde + montant, dateOuverture, tauxRemuneration);
    }

    @Override
    public CompteEpargne debiter(Double montant) throws Exception {
        if (montant == null || !Double.isFinite(montant) || montant <= 0) {
            throw new Exception("Le montant doit être positif.");
        }
        double nouveauSolde = solde - montant;
        if (nouveauSolde < 0) {
            throw new Exception("Solde insuffisant.");
        }
        return new CompteEpargne(numero, titulaire, nouveauSolde, dateOuverture, tauxRemuneration);
    }
}
