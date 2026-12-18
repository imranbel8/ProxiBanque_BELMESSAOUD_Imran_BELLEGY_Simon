package com.example.proxibanque.adapter.in.web;

import com.example.proxibanque.application.port.in.GererCompte;
import com.example.proxibanque.domain.Compte;
import com.example.proxibanque.domain.CompteCourant;
import com.example.proxibanque.domain.TypeCompte;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/clients/{client}/comptes")
public class CompteController {

    record Demande(TypeCompte type, Double solde) {
    }

    record Reponse(String numero, UUID titulaire, TypeCompte type, Double solde, LocalDate dateOuverture) {

        Reponse(Compte compte) {
            this(compte.numero(), compte.titulaire(),
                    compte instanceof CompteCourant ? TypeCompte.COURANT : TypeCompte.EPARGNE,
                    compte.solde(), compte.dateOuverture());
        }
    }

    private final GererCompte comptes;

    public CompteController(GererCompte comptes) {
        this.comptes = comptes;
    }

    @GetMapping
    public List<Reponse> consulter(@PathVariable UUID client) throws Exception {
        return comptes.consulter(client).stream().map(Reponse::new).toList();
    }

    @PostMapping
    public Reponse ouvrir(@PathVariable UUID client, @RequestBody Demande demande) throws Exception {
        return new Reponse(comptes.ouvrir(client, demande.type(), demande.solde()));
    }
}
