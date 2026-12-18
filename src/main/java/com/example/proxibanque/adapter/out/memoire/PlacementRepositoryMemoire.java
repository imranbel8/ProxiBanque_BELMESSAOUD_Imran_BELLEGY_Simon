package com.example.proxibanque.adapter.out.memoire;

import com.example.proxibanque.application.port.out.PlacementRepository;
import com.example.proxibanque.domain.Placement;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PlacementRepositoryMemoire implements PlacementRepository {
    List<Placement> placements = new ArrayList<>();

    @Override
    public List<Placement> trouverParTitulaire(UUID titulaire) {
        List<Placement> res = new ArrayList<>();
        for (Placement placement : placements) {
            if (placement.titulaire().equals(titulaire)) {
                res.add(placement);
            }
        }
        return res;
    }

    @Override
    public void enregistrer(Placement placement) {
        placements.add(placement);
    }

    @Override
    public void supprimerParTitulaire(UUID titulaire) {
        placements.removeIf(placement -> placement.titulaire().equals(titulaire));
    }
}
