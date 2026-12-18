package com.example.proxibanque.adapter.in.web;

import com.example.proxibanque.application.port.in.EffectuerVirement;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/virements")
public class VirementController {

    record Demande(String source, String destination, Double montant) {
    }

    private final EffectuerVirement virements;

    public VirementController(EffectuerVirement virements) {
        this.virements = virements;
    }

    @PostMapping
    public void virer(@RequestBody Demande demande) throws Exception {
        virements.virer(demande.source(), demande.destination(), demande.montant());
    }
}
