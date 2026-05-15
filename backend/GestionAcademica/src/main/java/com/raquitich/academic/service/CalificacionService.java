package com.raquitich.academic.service;

import com.raquitich.academic.dto.CalificacionRequest;
import com.raquitich.academic.dto.CalificacionResponse;
import com.raquitich.academic.model.Calificacion;
import com.raquitich.academic.model.EstadoMatricula;
import com.raquitich.academic.model.Matricula;
import com.raquitich.academic.repository.CalificacionRepository;
import com.raquitich.academic.repository.MatriculaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CalificacionService {

    private final CalificacionRepository calificacionRepository;
    private final MatriculaRepository matriculaRepository;

    public CalificacionService(CalificacionRepository calificacionRepository,
                               MatriculaRepository matriculaRepository) {
        this.calificacionRepository = calificacionRepository;
        this.matriculaRepository = matriculaRepository;
    }

    @Transactional
    public CalificacionResponse registrar(CalificacionRequest request) {
        Matricula matricula = matriculaRepository.findById(request.getMatriculaId())
                .orElseThrow(() -> new RuntimeException("Matrícula no encontrada"));

        if (matricula.getEstado() == EstadoMatricula.ANULADA) {
            throw new RuntimeException("No se pueden registrar calificaciones en una matrícula anulada");
        }

        Calificacion calificacion = new Calificacion();
        calificacion.setMatricula(matricula);
        calificacion.setTipo(request.getTipo());
        calificacion.setDescripcion(request.getDescripcion());
        calificacion.setNota(request.getNota());
        calificacion.setFecha(request.getFecha());

        return new CalificacionResponse(calificacionRepository.save(calificacion));
    }

    public List<CalificacionResponse> listarPorMatricula(Long matriculaId) {
        return calificacionRepository.findByMatriculaId(matriculaId)
                .stream()
                .map(CalificacionResponse::new)
                .toList();
    }

    public List<CalificacionResponse> listarPorSeccion(Long seccionId) {
        return calificacionRepository.findByMatriculaSeccionId(seccionId)
                .stream()
                .map(CalificacionResponse::new)
                .toList();
    }

    @Transactional
    public CalificacionResponse actualizar(Long id, CalificacionRequest request) {
        Calificacion c = calificacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Calificación no encontrada"));

        c.setTipo(request.getTipo());
        c.setDescripcion(request.getDescripcion());
        c.setNota(request.getNota());
        if (request.getFecha() != null) {
            c.setFecha(request.getFecha());
        }

        return new CalificacionResponse(calificacionRepository.save(c));
    }
}
