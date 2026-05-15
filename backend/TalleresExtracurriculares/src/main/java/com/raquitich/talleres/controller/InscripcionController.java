package com.raquitich.talleres.controller;

import com.raquitich.talleres.dto.InscripcionRequest;
import com.raquitich.talleres.dto.InscripcionResponse;
import com.raquitich.talleres.service.InscripcionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inscripciones")
public class InscripcionController {

    private final InscripcionService inscripcionService;

    public InscripcionController(InscripcionService inscripcionService) {
        this.inscripcionService = inscripcionService;
    }

    /**
     * El estudiante se inscribe en un taller.
     * El username se toma automáticamente del JWT.
     */
    @PostMapping
    @PreAuthorize("hasRole('ESTUDIANTE')")
    public ResponseEntity<InscripcionResponse> inscribirse(
            @Valid @RequestBody InscripcionRequest request,
            Authentication authentication) {

        String username = authentication.getName();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(inscripcionService.inscribir(request.getTallerId(), username));
    }

    /**
     * Docentes y directivos consultan los estudiantes inscritos en un taller.
     */
    @GetMapping("/taller/{tallerId}")
    @PreAuthorize("hasAnyRole('DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<List<InscripcionResponse>> listarPorTaller(@PathVariable Long tallerId) {
        return ResponseEntity.ok(inscripcionService.listarPorTaller(tallerId));
    }

    /**
     * El estudiante consulta sus propias inscripciones.
     */
    @GetMapping("/mis-talleres")
    @PreAuthorize("hasRole('ESTUDIANTE')")
    public ResponseEntity<List<InscripcionResponse>> misTalleres(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(inscripcionService.listarPorEstudiante(username));
    }

    /**
     * Docentes y directivos pueden cancelar una inscripción.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<InscripcionResponse> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(inscripcionService.cancelar(id));
    }
}
