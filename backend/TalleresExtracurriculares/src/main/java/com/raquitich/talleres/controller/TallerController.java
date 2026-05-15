package com.raquitich.talleres.controller;

import com.raquitich.talleres.dto.TallerRequest;
import com.raquitich.talleres.dto.TallerResponse;
import com.raquitich.talleres.service.TallerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/talleres")
public class TallerController {

    private final TallerService tallerService;

    public TallerController(TallerService tallerService) {
        this.tallerService = tallerService;
    }

    /**
     * Solo docentes y directivos pueden crear talleres.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<TallerResponse> crear(@Valid @RequestBody TallerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tallerService.crear(request));
    }

    /**
     * Docentes y directivos ven todos los talleres (incluyendo cerrados/cancelados).
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<List<TallerResponse>> listarTodos() {
        return ResponseEntity.ok(tallerService.listarTodos());
    }

    /**
     * Estudiantes ven solo los talleres disponibles (abiertos).
     */
    @GetMapping("/disponibles")
    @PreAuthorize("hasAnyRole('ESTUDIANTE', 'DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<List<TallerResponse>> listarDisponibles() {
        return ResponseEntity.ok(tallerService.listarDisponibles());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ESTUDIANTE', 'DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<TallerResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(tallerService.obtenerPorId(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<TallerResponse> actualizar(@PathVariable Long id,
                                                     @Valid @RequestBody TallerRequest request) {
        return ResponseEntity.ok(tallerService.actualizar(id, request));
    }

    /**
     * Cerrar inscripciones del taller.
     */
    @PutMapping("/{id}/cerrar")
    @PreAuthorize("hasAnyRole('DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<TallerResponse> cerrar(@PathVariable Long id) {
        return ResponseEntity.ok(tallerService.cerrar(id));
    }

    /**
     * Cancelar un taller.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('DOCENTE', 'DIRECTIVO', 'ADMIN')")
    public ResponseEntity<TallerResponse> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(tallerService.cancelar(id));
    }
}
