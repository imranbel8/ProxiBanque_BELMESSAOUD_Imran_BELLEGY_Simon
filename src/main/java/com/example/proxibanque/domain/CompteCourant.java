package com.example.proxibanque.domain;

import java.time.LocalDate;
import java.util.UUID;

public record CompteCourant(String numero, UUID titulaire, Double solde, LocalDate dateOuverture,
                            Double decouvertAutorise) implements Compte {

    public static final Double DECOUVERT_PAR_DEFAUT = 1000.0;

    @Override
    public CompteCourant crediter(Double montant) throws Exception {
        if (montant == null || !Double.isFinite(montant) || montant <= 0) {
            throw new Exception("Le montant doit être positif.");
        }
        return new CompteCourant(numero, titulaire, solde + montant, dateOuverture, decouvertAutorise);
    }

    @Override
    public CompteCourant debiter(Double montant) throws Exception {
        if (montant == null || !Double.isFinite(montant) || montant <= 0) {
            throw new Exception("Le montant doit être positif.");
        }
        double nouveauSolde = solde - montant;
        if (nouveauSolde < -decouvertAutorise) {
            throw new Exception("Découvert autorisé dépassé.");
        }
        return new CompteCourant(numero, titulaire, nouveauSolde, dateOuverture, decouvertAutorise);
    }
}
