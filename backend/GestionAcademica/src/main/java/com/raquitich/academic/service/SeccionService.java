package com.raquitich.academic.service;

import com.raquitich.academic.dto.SeccionRequest;
import com.raquitich.academic.dto.SeccionResponse;
import com.raquitich.academic.model.Asignatura;
import com.raquitich.academic.model.Seccion;
import com.raquitich.academic.repository.AsignaturaRepository;
import com.raquitich.academic.repository.SeccionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SeccionService {

    private final SeccionRepository seccionRepository;
    private final AsignaturaRepository asignaturaRepository;

    public SeccionService(SeccionRepository seccionRepository,
                          AsignaturaRepository asignaturaRepository) {
        this.seccionRepository = seccionRepository;
        this.asignaturaRepository = asignaturaRepository;
    }

    @Transactional
    public SeccionResponse crear(SeccionRequest request) {
        if (seccionRepository.existsByCodigo(request.getCodigo())) {
            throw new RuntimeException("Ya existe una sección con el código: " + request.getCodigo());
        }

        Asignatura asignatura = asignaturaRepository.findById(request.getAsignaturaId())
                .orElseThrow(() -> new RuntimeException("Asignatura no encontrada"));

        Seccion seccion = new Seccion();
        seccion.setCodigo(request.getCodigo());
        seccion.setAsignatura(asignatura);
        seccion.setDocenteUsername(request.getDocenteUsername());
        seccion.setAnio(request.getAnio());
        seccion.setSemestre(request.getSemestre());
        seccion.setCupoMaximo(request.getCupoMaximo());
        seccion.setActiva(true);

        return new SeccionResponse(seccionRepository.save(seccion));
    }

    public List<SeccionResponse> listar() {
        return seccionRepository.findByActivaTrue()
                .stream()
                .map(SeccionResponse::new)
                .toList();
    }

    public SeccionResponse obtenerPorId(Long id) {
        Seccion s = seccionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sección no encontrada"));
        return new SeccionResponse(s);
    }

    public List<SeccionResponse> listarPorAsignatura(Long asignaturaId) {
        return seccionRepository.findByAsignaturaIdAndActivaTrue(asignaturaId)
                .stream()
                .map(SeccionResponse::new)
                .toList();
    }

    public List<SeccionResponse> listarPorDocente(String docenteUsername) {
        return seccionRepository.findByDocenteUsernameAndActivaTrue(docenteUsername)
                .stream()
                .map(SeccionResponse::new)
                .toList();
    }

    @Transactional
    public SeccionResponse actualizar(Long id, SeccionRequest request) {
        Seccion s = seccionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sección no encontrada"));

        if (!s.getCodigo().equals(request.getCodigo())
                && seccionRepository.existsByCodigo(request.getCodigo())) {
            throw new RuntimeException("Ya existe una sección con el código: " + request.getCodigo());
        }

        Asignatura asignatura = asignaturaRepository.findById(request.getAsignaturaId())
                .orElseThrow(() -> new RuntimeException("Asignatura no encontrada"));

        s.setCodigo(request.getCodigo());
        s.setAsignatura(asignatura);
        s.setDocenteUsername(request.getDocenteUsername());
        s.setAnio(request.getAnio());
        s.setSemestre(request.getSemestre());
        s.setCupoMaximo(request.getCupoMaximo());

        return new SeccionResponse(seccionRepository.save(s));
    }

    @Transactional
    public SeccionResponse desactivar(Long id) {
        Seccion s = seccionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sección no encontrada"));
        s.setActiva(false);
        return new SeccionResponse(seccionRepository.save(s));
    }
}
