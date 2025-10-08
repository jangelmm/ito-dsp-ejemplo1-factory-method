package com.example.solid.factorymethodejemplo.factory;

import com.example.solid.factorymethodejemplo.transport.Camion;
import com.example.solid.factorymethodejemplo.transport.Transporte;
import org.springframework.stereotype.Component;

@Component("terrestre")
public class LogisticaTerrestre extends Logistica {
    @Override
    public Transporte crearTransporte() {
        return new Camion();
    }
}
