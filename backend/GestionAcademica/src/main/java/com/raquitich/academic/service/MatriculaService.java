package com.raquitich.academic.service;

import com.raquitich.academic.dto.MatriculaRequest;
import com.raquitich.academic.dto.MatriculaResponse;
import com.raquitich.academic.model.EstadoMatricula;
import com.raquitich.academic.model.Matricula;
import com.raquitich.academic.model.Seccion;
import com.raquitich.academic.repository.MatriculaRepository;
import com.raquitich.academic.repository.SeccionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final SeccionRepository seccionRepository;

    public MatriculaService(MatriculaRepository matriculaRepository,
                            SeccionRepository seccionRepository) {
        this.matriculaRepository = matriculaRepository;
        this.seccionRepository = seccionRepository;
    }

    @Transactional
    public MatriculaResponse matricular(MatriculaRequest request) {
        Seccion seccion = seccionRepository.findById(request.getSeccionId())
                .orElseThrow(() -> new RuntimeException("Sección no encontrada"));

        if (!seccion.isActiva()) {
            throw new RuntimeException("La sección no está activa");
        }

        // Verificar que no esté ya matriculado en esta sección
        matriculaRepository.findBySeccionIdAndEstudianteUsernameAndEstado(
                request.getSeccionId(),
                request.getEstudianteUsername(),
                EstadoMatricula.ACTIVA
        ).ifPresent(m -> {
            throw new RuntimeException("El estudiante ya está matriculado en esta sección");
        });

        // Verificar cupo disponible
        long inscritos = matriculaRepository.countBySeccionIdAndEstado(
                request.getSeccionId(), EstadoMatricula.ACTIVA);
        if (inscritos >= seccion.getCupoMaximo()) {
            throw new RuntimeException("No hay cupo disponible en esta sección");
        }

        Matricula matricula = new Matricula();
        matricula.setSeccion(seccion);
        matricula.setEstudianteUsername(request.getEstudianteUsername());
        matricula.setEstado(EstadoMatricula.ACTIVA);

        return new MatriculaResponse(matriculaRepository.save(matricula));
    }

    public List<MatriculaResponse> listarPorSeccion(Long seccionId) {
        return matriculaRepository.findBySeccionIdAndEstado(seccionId, EstadoMatricula.ACTIVA)
                .stream()
                .map(MatriculaResponse::new)
                .toList();
    }

    public List<MatriculaResponse> listarPorEstudiante(String estudianteUsername) {
        return matriculaRepository.findByEstudianteUsernameAndEstado(
                        estudianteUsername, EstadoMatricula.ACTIVA)
                .stream()
                .map(MatriculaResponse::new)
                .toList();
    }

    @Transactional
    public MatriculaResponse anular(Long id) {
        Matricula m = matriculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matrícula no encontrada"));

        if (m.getEstado() == EstadoMatricula.ANULADA) {
            throw new RuntimeException("La matrícula ya está anulada");
        }

        m.setEstado(EstadoMatricula.ANULADA);
        return new MatriculaResponse(matriculaRepository.save(m));
    }
}
