package com.example.proxibanque.application.port.out;

import com.example.proxibanque.domain.Placement;

import java.util.List;
import java.util.UUID;

public interface PlacementRepository {

    List<Placement> trouverParTitulaire(UUID titulaire);

    void enregistrer(Placement placement);

    void supprimerParTitulaire(UUID titulaire);
}
