package com.raquitich.observaciones.controller;

import com.raquitich.observaciones.dto.ObservacionRequest;
import com.raquitich.observaciones.dto.ObservacionResponse;
import com.raquitich.observaciones.model.TipoObservacion;
import com.raquitich.observaciones.service.ObservacionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/observaciones")
public class ObservacionController {

    private final ObservacionService observacionService;

    public ObservacionController(ObservacionService observacionService) {
        this.observacionService = observacionService;
    }

    /**
     * Docentes y directivos registran una nueva anotación.
     * El autor se toma del JWT.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<ObservacionResponse> registrar(
            @Valid @RequestBody ObservacionRequest request,
            Authentication authentication) {

        String autorUsername = authentication.getName();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(observacionService.registrar(request, autorUsername));
    }

    /**
     * Docentes y directivos modifican una anotación.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<ObservacionResponse> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ObservacionRequest request) {
        return ResponseEntity.ok(observacionService.actualizar(id, request));
    }

    /**
     * Docentes y directivos ven todas las anotaciones.
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<List<ObservacionResponse>> listarTodas() {
        return ResponseEntity.ok(observacionService.listarTodas());
    }

    /**
     * Docentes y directivos ven las anotaciones de un estudiante específico.
     */
    @GetMapping("/estudiante/{username}")
    @PreAuthorize("hasAnyRole('DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<List<ObservacionResponse>> listarPorEstudiante(
            @PathVariable String username,
            @RequestParam(required = false) TipoObservacion tipo) {

        if (tipo != null) {
            return ResponseEntity.ok(observacionService.listarPorEstudianteYTipo(username, tipo));
        }
        return ResponseEntity.ok(observacionService.listarPorEstudiante(username));
    }

    /**
     * El estudiante ve SOLO sus propias anotaciones.
     * Se identifica por el JWT.
     */
    @GetMapping("/mis-observaciones")
    @PreAuthorize("hasRole('ESTUDIANTE')")
    public ResponseEntity<List<ObservacionResponse>> misObservaciones(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(observacionService.listarPorEstudiante(username));
    }

    /**
     * Docentes y directivos ven sus propias anotaciones creadas.
     */
    @GetMapping("/mis-registros")
    @PreAuthorize("hasAnyRole('DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<List<ObservacionResponse>> misRegistros(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(observacionService.listarPorAutor(username));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<ObservacionResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(observacionService.obtenerPorId(id));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        observacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
