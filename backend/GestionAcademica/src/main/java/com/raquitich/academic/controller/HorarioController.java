package com.raquitich.academic.controller;

import com.raquitich.academic.dto.HorarioRequest;
import com.raquitich.academic.dto.HorarioResponse;
import com.raquitich.academic.service.HorarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/horarios")
public class HorarioController {

    private final HorarioService horarioService;

    public HorarioController(HorarioService horarioService) {
        this.horarioService = horarioService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN')")
    public ResponseEntity<HorarioResponse> crear(@Valid @RequestBody HorarioRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(horarioService.crear(request));
    }

    @GetMapping("/seccion/{seccionId}")
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN', 'DOCENTE', 'ESTUDIANTE')")
    public ResponseEntity<List<HorarioResponse>> listarPorSeccion(@PathVariable Long seccionId) {
        return ResponseEntity.ok(horarioService.listarPorSeccion(seccionId));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN')")
    public ResponseEntity<HorarioResponse> actualizar(@PathVariable Long id,
                                                      @Valid @RequestBody HorarioRequest request) {
        return ResponseEntity.ok(horarioService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        horarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
