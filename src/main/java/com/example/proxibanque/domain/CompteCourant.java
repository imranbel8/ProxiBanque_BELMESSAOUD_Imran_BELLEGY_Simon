package com.example.proxibanque.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record CompteCourant(String numero, UUID titulaire, BigDecimal solde, LocalDate dateOuverture,
                            BigDecimal decouvertAutorise) implements Compte {

    public static final BigDecimal DECOUVERT_PAR_DEFAUT = new BigDecimal("1000");
}
