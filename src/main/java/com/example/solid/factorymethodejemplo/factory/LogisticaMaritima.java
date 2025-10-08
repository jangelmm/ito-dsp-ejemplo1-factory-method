package com.example.solid.factorymethodejemplo.factory;

import com.example.solid.factorymethodejemplo.transport.Barco;
import com.example.solid.factorymethodejemplo.transport.Transporte;
import org.springframework.stereotype.Component;

@Component("maritima")
public class LogisticaMaritima extends Logistica {
    @Override
    public Transporte crearTransporte() {
        return new Barco();
    }
}
