package com.example.proxibanque.domain;

import java.math.BigDecimal;
import java.util.UUID;

public record Placement(UUID titulaire, PlaceBoursiere place, BigDecimal montant) {
}
