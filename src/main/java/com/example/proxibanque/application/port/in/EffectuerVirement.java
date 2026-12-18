package com.example.proxibanque.application.port.in;

import java.math.BigDecimal;

public interface EffectuerVirement {

    void virer(String source, String destination, BigDecimal montant);
}
