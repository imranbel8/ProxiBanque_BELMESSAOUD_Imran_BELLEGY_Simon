package com.example.proxibanque.application.port.in;

public interface EffectuerVirement {

    void virer(String source, String destination, Double montant) throws Exception;
}
