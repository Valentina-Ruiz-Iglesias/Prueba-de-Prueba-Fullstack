package com.raquitich.vida.controller;

import com.raquitich.vida.dto.ResumenAcademicoRequest;
import com.raquitich.vida.dto.ResumenAcademicoResponse;
import com.raquitich.vida.service.ResumenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/resumenes")
public class ResumenController {

    private final ResumenService resumenService;

    public ResumenController(ResumenService resumenService) {
        this.resumenService = resumenService;
    }

    /**
     * Solo el directivo puede generar resúmenes académicos.
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN')")
    public ResponseEntity<ResumenAcademicoResponse> crear(
            @Valid @RequestBody ResumenAcademicoRequest request,
            Authentication authentication) {

        String generadoPor = authentication.getName();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(resumenService.crear(request, generadoPor));
    }

    @GetMapping("/estudiante/{username}")
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN')")
    public ResponseEntity<List<ResumenAcademicoResponse>> listarPorEstudiante(
            @PathVariable String username) {
        return ResponseEntity.ok(resumenService.listarPorEstudiante(username));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN')")
    public ResponseEntity<List<ResumenAcademicoResponse>> listarTodos() {
        return ResponseEntity.ok(resumenService.listarTodos());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('DIRECTIVO', 'ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        resumenService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
