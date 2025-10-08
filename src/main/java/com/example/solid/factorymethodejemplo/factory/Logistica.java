package com.example.solid.factorymethodejemplo.factory;

import com.example.solid.factorymethodejemplo.transport.Transporte;

public abstract class Logistica {

    // Aquí usamos el  "Factory Method"
    public abstract Transporte crearTransporte();

    public String planificarEntrega() {
        // Usamos la fábrica para crear un producto
        Transporte transporte = crearTransporte();
        // Usamos el producto retornandolo
        return transporte.entregar();
    }
}