package com.raquitich.vida.controller;

import com.raquitich.vida.dto.ProgresoEstudianteResponse;
import com.raquitich.vida.service.ProgresoService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/progreso")
public class ProgresoController {

    private final ProgresoService progresoService;

    public ProgresoController(ProgresoService progresoService) {
        this.progresoService = progresoService;
    }

    /**
     * El estudiante consulta su propio progreso.
     * Se identifica automáticamente desde el JWT.
     */
    @GetMapping("/mi-progreso")
    @PreAuthorize("hasRole('ESTUDIANTE')")
    public ResponseEntity<ProgresoEstudianteResponse> miProgreso(
            Authentication authentication,
            HttpServletRequest request) {

        String username = authentication.getName();
        String token = extraerToken(request);
        return ResponseEntity.ok(progresoService.obtenerProgreso(username, token));
    }

    /**
     * Docentes y directivos consultan el progreso de un estudiante específico.
     */
    @GetMapping("/estudiante/{username}")
    @PreAuthorize("hasAnyRole('DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<ProgresoEstudianteResponse> progresoPorEstudiante(
            @PathVariable String username,
            HttpServletRequest request) {

        String token = extraerToken(request);
        return ResponseEntity.ok(progresoService.obtenerProgreso(username, token));
    }

    /**
     * Docentes y directivos consultan el progreso de todos los estudiantes.
     */
    @GetMapping("/todos")
    @PreAuthorize("hasAnyRole('DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<List<ProgresoEstudianteResponse>> progresoTodos(HttpServletRequest request) {

        String token = extraerToken(request);
        return ResponseEntity.ok(progresoService.obtenerProgresoTodos(token));
    }

    private String extraerToken(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            return header.substring(7);
        }
        throw new RuntimeException("Token de autorización no encontrado");
    }
}
