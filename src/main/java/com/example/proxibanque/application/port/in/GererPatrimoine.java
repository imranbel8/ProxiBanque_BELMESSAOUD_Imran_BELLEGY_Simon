package com.example.proxibanque.application.port.in;

import com.example.proxibanque.domain.PlaceBoursiere;
import com.example.proxibanque.domain.Placement;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface GererPatrimoine {

    List<Placement> consulter(UUID client);

    void placer(UUID client, PlaceBoursiere place, Double montant) throws Exception;
}
