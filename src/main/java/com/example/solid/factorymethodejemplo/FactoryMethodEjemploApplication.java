package com.example.solid.factorymethodejemplo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class FactoryMethodEjemploApplication {

	public static void main(String[] args) {
		SpringApplication.run(FactoryMethodEjemploApplication.class, args);
	}

    @GetMapping("/hello")
    public String sayHello(@RequestParam(value = "myName", defaultValue = "World") String name) {
        return String.format("Hello %s!", name);
    }
}

/*
En el navegador
http://localhost:8080/api/logistica/entrega/terrestre
http://localhost:8080/api/logistica/entrega/maritima
http://localhost:8080/api/logistica/entrega/aerea
 */