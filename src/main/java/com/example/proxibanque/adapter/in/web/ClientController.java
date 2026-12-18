package com.example.proxibanque.adapter.in.web;

import com.example.proxibanque.application.port.in.GererClient;
import com.example.proxibanque.domain.Client;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final GererClient clients;

    public ClientController(GererClient clients) {
        this.clients = clients;
    }

    @GetMapping("/{id}")
    public Client consulter(@PathVariable UUID id) throws Exception {
        return clients.consulter(id);
    }

    @PostMapping
    public void creer(@RequestBody Client client) throws Exception {
        clients.creer(client);
    }

    @PutMapping
    public void modifier(@RequestBody Client client) throws Exception {
        clients.modifier(client);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable UUID id) throws Exception {
        clients.supprimer(id);
    }
}
