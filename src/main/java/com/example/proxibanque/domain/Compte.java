package com.example.proxibanque.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public sealed interface Compte permits CompteCourant, CompteEpargne {

    String numero();

    UUID titulaire();

    BigDecimal solde();

    LocalDate dateOuverture();
}
