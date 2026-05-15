package com.raquitich.vida.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

/**
 * Cliente HTTP para comunicarse con GestionAcademica (:8083).
 * Reenvía el JWT del usuario actual para mantener la autenticación.
 */
@Component
public class AcademicaServiceClient {

    private static final Logger log = LoggerFactory.getLogger(AcademicaServiceClient.class);

    @Value("${app.services.academica-url}")
    private String academicaUrl;

    private final RestTemplate restTemplate;

    public AcademicaServiceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Obtiene las matrículas activas de un estudiante.
     */
    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> obtenerMatriculasPorEstudiante(String username, String token) {
        String url = academicaUrl + "/matriculas/estudiante/" + username;
        try {
            ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
                    url, HttpMethod.GET, crearRequestConToken(token),
                    new ParameterizedTypeReference<>() {}
            );
            return response.getBody() != null ? response.getBody() : List.of();
        } catch (HttpClientErrorException e) {
            log.warn("Error al obtener matrículas de '{}': {} - {}", username, e.getStatusCode(), e.getMessage());
            return List.of();
        }
    }

    /**
     * Obtiene las calificaciones de una matrícula.
     */
    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> obtenerCalificacionesPorMatricula(Long matriculaId, String token) {
        String url = academicaUrl + "/calificaciones/matricula/" + matriculaId;
        try {
            ResponseEntity<List<Map<String, Object>>> response = restTemplate.exchange(
                    url, HttpMethod.GET, crearRequestConToken(token),
                    new ParameterizedTypeReference<>() {}
            );
            return response.getBody() != null ? response.getBody() : List.of();
        } catch (HttpClientErrorException e) {
            log.warn("Error al obtener calificaciones de matrícula {}: {}", matriculaId, e.getMessage());
            return List.of();
        }
    }

    /**
     * Obtiene el detalle de una sección.
     */
    @SuppressWarnings("unchecked")
    public Map<String, Object> obtenerSeccion(Long seccionId, String token) {
        String url = academicaUrl + "/secciones/" + seccionId;
        try {
            ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
                    url, HttpMethod.GET, crearRequestConToken(token),
                    new ParameterizedTypeReference<>() {}
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            log.warn("Error al obtener sección {}: {}", seccionId, e.getMessage());
            return Map.of();
        }
    }

    private HttpEntity<Void> crearRequestConToken(String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        return new HttpEntity<>(headers);
    }
}
