package com.raquitich.academic.controller;

import com.raquitich.academic.dto.AsignaturaRequest;
import com.raquitich.academic.dto.AsignaturaResponse;
import com.raquitich.academic.service.AsignaturaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/asignaturas")
public class AsignaturaController {

    private final AsignaturaService asignaturaService;

    public AsignaturaController(AsignaturaService asignaturaService) {
        this.asignaturaService = asignaturaService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN')")
    public ResponseEntity<AsignaturaResponse> crear(@Valid @RequestBody AsignaturaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(asignaturaService.crear(request));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN', 'DOCENTE', 'ESTUDIANTE')")
    public ResponseEntity<List<AsignaturaResponse>> listar() {
        return ResponseEntity.ok(asignaturaService.listar());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN', 'DOCENTE', 'ESTUDIANTE')")
    public ResponseEntity<AsignaturaResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(asignaturaService.obtenerPorId(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN')")
    public ResponseEntity<AsignaturaResponse> actualizar(@PathVariable Long id,
                                                         @Valid @RequestBody AsignaturaRequest request) {
        return ResponseEntity.ok(asignaturaService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN')")
    public ResponseEntity<AsignaturaResponse> desactivar(@PathVariable Long id) {
        return ResponseEntity.ok(asignaturaService.desactivar(id));
    }
}
