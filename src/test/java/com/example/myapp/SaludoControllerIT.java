package com.example.myapp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

// Prueba de integracion: levanta la app real; la ejecuta Failsafe en verify
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SaludoControllerIT {
    @LocalServerPort
    private int port;

    @Test
    void elEndpointResponde() throws Exception {
        var request = HttpRequest.newBuilder(
                URI.create("http://localhost:" + port + "/saludo?nombre=CI")).build();

        var response = HttpClient.newHttpClient()
                .send(request, HttpResponse.BodyHandlers.ofString());

        assertEquals(200, response.statusCode());
        assertEquals("Hola, CI", response.body());
    }
}
