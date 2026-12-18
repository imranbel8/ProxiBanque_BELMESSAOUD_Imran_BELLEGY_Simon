package com.example.proxibanque.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record CompteEpargne(String numero, UUID titulaire, BigDecimal solde, LocalDate dateOuverture,
                            BigDecimal tauxRemuneration) implements Compte {

    public static final BigDecimal TAUX_PAR_DEFAUT = new BigDecimal("0.03");
}
