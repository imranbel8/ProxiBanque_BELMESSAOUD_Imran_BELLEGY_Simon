package com.example.proxibanque.domain;

import java.time.LocalDate;
import java.util.UUID;

public sealed interface Compte permits CompteCourant, CompteEpargne {

    String numero();
    UUID titulaire();
    Double solde();
    Compte crediter(Double montant) throws Exception;
    Compte debiter(Double montant) throws Exception;
    LocalDate dateOuverture();
}
