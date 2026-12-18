package com.example.proxibanque;

import com.example.proxibanque.adapter.out.memoire.ClientRepositoryMemoire;
import com.example.proxibanque.adapter.out.memoire.CompteRepositoryMemoire;
import com.example.proxibanque.adapter.out.memoire.PlacementRepositoryMemoire;
import com.example.proxibanque.application.port.in.EffectuerVirement;
import com.example.proxibanque.application.port.in.GererClient;
import com.example.proxibanque.application.port.in.GererPatrimoine;
import com.example.proxibanque.application.port.in.OuvrirCompte;
import com.example.proxibanque.application.port.out.ClientRepository;
import com.example.proxibanque.application.port.out.CompteRepository;
import com.example.proxibanque.application.port.out.PlacementRepository;
import com.example.proxibanque.application.service.ClientService;
import com.example.proxibanque.application.service.CompteService;
import com.example.proxibanque.application.service.PatrimoineService;
import com.example.proxibanque.application.service.VirementService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProxiBanqueApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProxiBanqueApplication.class, args);
    }

    @Bean
    ClientRepository clientRepository() {
        return new ClientRepositoryMemoire();
    }

    @Bean
    CompteRepository compteRepository() {
        return new CompteRepositoryMemoire();
    }

    @Bean
    PlacementRepository placementRepository() {
        return new PlacementRepositoryMemoire();
    }

    @Bean
    GererClient gererClient(ClientRepository clients, CompteRepository comptes, PlacementRepository placements) {
        return new ClientService(clients, comptes, placements);
    }

    @Bean
    OuvrirCompte ouvrirCompte(ClientRepository clients, CompteRepository comptes) {
        return new CompteService(clients, comptes);
    }

    @Bean
    EffectuerVirement effectuerVirement(CompteRepository comptes) {
        return new VirementService(comptes);
    }

    @Bean
    GererPatrimoine gererPatrimoine(PlacementRepository placements, CompteRepository comptes) {
        return new PatrimoineService(placements, comptes);
    }
}
