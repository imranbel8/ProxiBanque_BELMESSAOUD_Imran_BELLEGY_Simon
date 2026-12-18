package com.example.proxibanque.adapter.in.web;

import com.example.proxibanque.application.port.in.GererPatrimoine;
import com.example.proxibanque.domain.PlaceBoursiere;
import com.example.proxibanque.domain.Placement;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/clients/{client}/placements")
public class PlacementController {

    record Demande(PlaceBoursiere place, Double montant) {
    }

    private final GererPatrimoine patrimoine;

    public PlacementController(GererPatrimoine patrimoine) {
        this.patrimoine = patrimoine;
    }

    @GetMapping
    public List<Placement> consulter(@PathVariable UUID client) {
        return patrimoine.consulter(client);
    }

    @PostMapping
    public void placer(@PathVariable UUID client, @RequestBody Demande demande) throws Exception {
        patrimoine.placer(client, demande.place(), demande.montant());
    }
}
