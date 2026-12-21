package com.example.myapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaludoController {
    private final SaludoService service;

    public SaludoController(SaludoService service) {
        this.service = service;
    }

    @GetMapping("/saludo")
    public String saludo(@RequestParam(name = "nombre", required = false) String nombre) {
        return service.saludar(nombre);
    }
}
