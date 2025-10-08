package com.example.solid.factorymethodejemplo.transport;

import org.springframework.stereotype.Component;

@Component
public class Barco implements Transporte {
    @Override
    public String entregar() {
        return "Entrega por mar en un barco.";
    }
}