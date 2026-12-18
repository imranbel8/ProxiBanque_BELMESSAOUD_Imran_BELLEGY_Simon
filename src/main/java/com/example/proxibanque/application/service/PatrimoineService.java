package com.example.proxibanque.application.service;

import com.example.proxibanque.application.port.in.GererPatrimoine;
import com.example.proxibanque.application.port.out.CompteRepository;
import com.example.proxibanque.application.port.out.PlacementRepository;
import com.example.proxibanque.domain.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class PatrimoineService implements GererPatrimoine {
    PlacementRepository placements;
    CompteRepository comptes;

    public PatrimoineService(PlacementRepository placements, CompteRepository comptes) {
        this.placements = placements;
        this.comptes = comptes;
    }

    public List<Placement> consulter(UUID client) {
        return placements.trouverParTitulaire(client);
    }

    @Override
    public void placer(UUID client, PlaceBoursiere place, Double amount) throws Exception {
        if (place == null || amount == null)
            throw new Exception("Placement refusé: la place et le montant sont obligatoires.");
        if (amount <= 0)
            throw new Exception("Placement refusé: le montant est inférieur ou égal à 0.");
        List<Compte> compteClient = comptes.trouverParTitulaire(client);
        Patrimoine patrimoine = new Patrimoine(compteClient, consulter(client));
        if (!patrimoine.estFortune())
            throw new Exception("Placement refusé: le patrimoine n'est pas une fortune.");
        CompteCourant comptecourant = null;
        for (Compte compte : compteClient) {
            if (compte.getClass() == CompteCourant.class) {
                comptecourant = (CompteCourant) compte;
                break;
            }
        }
        if (comptecourant == null)
            throw new Exception("Placement refusé: le client ne détient pas de compte courant.");
        Compte compte = comptecourant.debiter(amount);
        comptes.enregistrer(compte);
        placements.enregistrer(new Placement(client, place, amount));
    }
}
