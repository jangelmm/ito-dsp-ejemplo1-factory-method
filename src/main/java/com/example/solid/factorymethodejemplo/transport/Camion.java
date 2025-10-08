package com.example.solid.factorymethodejemplo.transport;

import org.springframework.stereotype.Component;

@Component
public class Camion implements Transporte {
    @Override
    public String entregar() {
        return "Entrega por carretera en un camión.";
    }
}