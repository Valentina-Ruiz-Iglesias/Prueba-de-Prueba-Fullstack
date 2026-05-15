package com.raquitich.vida.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

/**
 * Cliente HTTP para comunicarse con GestionEstudiantes (:8082).
 * Reenvía el JWT del usuario actual para mantener la autenticación.
 */
@Component
public class EstudianteServiceClient {

    private static final Logger log = LoggerFactory.getLogger(EstudianteServiceClient.class);

    @Value("${app.services.estudiantes-url}")
    private String estudiantesUrl;

    private final RestTemplate restTemplate;

    public EstudianteServiceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Obtiene la lista de todos los estudiantes activos.
     */
    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> obtenerTodosLosEstudiantes(String token) {
        String url = estudiantesUrl + "/estudiantes";
        try {
            ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
                    url, HttpMethod.GET, crearRequestConToken(token),
                    new ParameterizedTypeReference<>() {}
            );
            return response.getBody() != null ? response.getBody() : List.of();
        } catch (HttpClientErrorException e) {
            log.warn("Error al obtener estudiantes: {} - {}", e.getStatusCode(), e.getMessage());
            return List.of();
        }
    }

    private HttpEntity<Void> crearRequestConToken(String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        return new HttpEntity<>(headers);
    }
}
