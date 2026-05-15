package com.raquitich.academic.controller;

import com.raquitich.academic.dto.SeccionRequest;
import com.raquitich.academic.dto.SeccionResponse;
import com.raquitich.academic.service.SeccionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/secciones")
public class SeccionController {

    private final SeccionService seccionService;

    public SeccionController(SeccionService seccionService) {
        this.seccionService = seccionService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN')")
    public ResponseEntity<SeccionResponse> crear(@Valid @RequestBody SeccionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(seccionService.crear(request));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN', 'DOCENTE', 'ESTUDIANTE')")
    public ResponseEntity<List<SeccionResponse>> listar() {
        return ResponseEntity.ok(seccionService.listar());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN', 'DOCENTE', 'ESTUDIANTE')")
    public ResponseEntity<SeccionResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(seccionService.obtenerPorId(id));
    }

    @GetMapping("/asignatura/{asignaturaId}")
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN', 'DOCENTE', 'ESTUDIANTE')")
    public ResponseEntity<List<SeccionResponse>> listarPorAsignatura(@PathVariable Long asignaturaId) {
        return ResponseEntity.ok(seccionService.listarPorAsignatura(asignaturaId));
    }

    @GetMapping("/docente/{docenteUsername}")
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN', 'DOCENTE')")
    public ResponseEntity<List<SeccionResponse>> listarPorDocente(@PathVariable String docenteUsername) {
        return ResponseEntity.ok(seccionService.listarPorDocente(docenteUsername));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN')")
    public ResponseEntity<SeccionResponse> actualizar(@PathVariable Long id,
                                                      @Valid @RequestBody SeccionRequest request) {
        return ResponseEntity.ok(seccionService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN')")
    public ResponseEntity<SeccionResponse> desactivar(@PathVariable Long id) {
        return ResponseEntity.ok(seccionService.desactivar(id));
    }
}
