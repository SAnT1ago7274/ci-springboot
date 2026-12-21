package com.example.myapp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

// Prueba unitaria: la ejecuta Surefire en la fase test
class SaludoServiceTest {
    private final SaludoService service = new SaludoService();

    @Test
    void saludaPorNombre() {
        assertEquals("Hola, Ana", service.saludar(" Ana "));
    }

    @Test
    void saludaAlMundoSiNoHayNombre() {
        assertEquals("Hola, mundo", service.saludar(""));
    }
}
