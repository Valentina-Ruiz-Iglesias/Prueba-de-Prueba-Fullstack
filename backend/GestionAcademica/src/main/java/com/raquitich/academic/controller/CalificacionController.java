package com.raquitich.academic.controller;

import com.raquitich.academic.dto.CalificacionRequest;
import com.raquitich.academic.dto.CalificacionResponse;
import com.raquitich.academic.service.CalificacionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/calificaciones")
public class CalificacionController {

    private final CalificacionService calificacionService;

    public CalificacionController(CalificacionService calificacionService) {
        this.calificacionService = calificacionService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('DOCENTE', 'ADMIN')")
    public ResponseEntity<CalificacionResponse> registrar(@Valid @RequestBody CalificacionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(calificacionService.registrar(request));
    }

    @GetMapping("/matricula/{matriculaId}")
    @PreAuthorize("hasAnyRole('DOCENTE', 'ADMIN', 'ESTUDIANTE')")
    public ResponseEntity<List<CalificacionResponse>> listarPorMatricula(@PathVariable Long matriculaId) {
        return ResponseEntity.ok(calificacionService.listarPorMatricula(matriculaId));
    }

    @GetMapping("/seccion/{seccionId}")
    @PreAuthorize("hasAnyRole('DOCENTE', 'ADMIN')")
    public ResponseEntity<List<CalificacionResponse>> listarPorSeccion(@PathVariable Long seccionId) {
        return ResponseEntity.ok(calificacionService.listarPorSeccion(seccionId));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('DOCENTE', 'ADMIN')")
    public ResponseEntity<CalificacionResponse> actualizar(@PathVariable Long id,
                                                           @Valid @RequestBody CalificacionRequest request) {
        return ResponseEntity.ok(calificacionService.actualizar(id, request));
    }
}
