package com.example.myapp;

import org.springframework.stereotype.Service;

@Service
public class SaludoService {
    public String saludar(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return "Hola, mundo";
        }
        return "Hola, " + nombre.trim();
    }
}
