package com.example.proxibanque.domain;

import java.util.UUID;

public record Client(UUID id, String nom, String prenom, String adresse, String codePostal,
                     String ville, String telephone) {
}
