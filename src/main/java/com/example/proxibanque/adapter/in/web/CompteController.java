package com.example.proxibanque.adapter.in.web;

import com.example.proxibanque.application.port.in.OuvrirCompte;
import com.example.proxibanque.domain.Compte;
import com.example.proxibanque.domain.TypeCompte;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/clients/{client}/comptes")
public class CompteController {

    record Demande(TypeCompte type, Double solde) {
    }

    private final OuvrirCompte comptes;

    public CompteController(OuvrirCompte comptes) {
        this.comptes = comptes;
    }

    @PostMapping
    public Compte ouvrir(@PathVariable UUID client, @RequestBody Demande demande) throws Exception {
        return comptes.ouvrir(client, demande.type(), demande.solde());
    }
}
