package com.example.solid.factorymethodejemplo.controller;

import com.example.solid.factorymethodejemplo.factory.Logistica;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/logistica")
public class LogisticaController {

    // Spring inyectará aquí TODAS las clases que extiendan de "Logistica"
    // y las guardará en un mapa usando el nombre que les dimos en @Component.
    // Ej: "terrestre" -> instancia de LogisticaTerrestre
    private final Map<String, Logistica> logisticaMap;

    @Autowired
    public LogisticaController(Map<String, Logistica> logisticaMap) {
        this.logisticaMap = logisticaMap;
    }

    @GetMapping("/entrega/{tipo}")
    public ResponseEntity<String> realizarEntrega(@PathVariable String tipo) {
        // Buscamos la fábrica correcta en el mapa usando el "tipo" de la URL
        return Optional.ofNullable(logisticaMap.get(tipo))
                .map(logistica -> {
                    // Si la encontramos, planificamos la entrega
                    String resultado = logistica.planificarEntrega();
                    return ResponseEntity.ok(resultado);
                })
                .orElse(ResponseEntity.badRequest().body("Tipo de logística no válido: " + tipo));
    }
}