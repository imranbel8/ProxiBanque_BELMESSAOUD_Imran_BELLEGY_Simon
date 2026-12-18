package com.example.proxibanque.domain;

import java.util.UUID;

public record Placement(UUID titulaire, PlaceBoursiere place, Double montant) {
}
