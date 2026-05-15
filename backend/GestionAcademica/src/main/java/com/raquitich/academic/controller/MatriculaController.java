package com.raquitich.academic.controller;

import com.raquitich.academic.dto.MatriculaRequest;
import com.raquitich.academic.dto.MatriculaResponse;
import com.raquitich.academic.service.MatriculaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/matriculas")
public class MatriculaController {

    private final MatriculaService matriculaService;

    public MatriculaController(MatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN')")
    public ResponseEntity<MatriculaResponse> matricular(@Valid @RequestBody MatriculaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(matriculaService.matricular(request));
    }

    @GetMapping("/seccion/{seccionId}")
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN', 'DOCENTE')")
    public ResponseEntity<List<MatriculaResponse>> listarPorSeccion(@PathVariable Long seccionId) {
        return ResponseEntity.ok(matriculaService.listarPorSeccion(seccionId));
    }

    @GetMapping("/estudiante/{username}")
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN', 'ESTUDIANTE')")
    public ResponseEntity<List<MatriculaResponse>> listarPorEstudiante(@PathVariable String username) {
        return ResponseEntity.ok(matriculaService.listarPorEstudiante(username));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN')")
    public ResponseEntity<MatriculaResponse> anular(@PathVariable Long id) {
        return ResponseEntity.ok(matriculaService.anular(id));
    }
}
