package com.raquitich.observaciones.service;

import com.raquitich.observaciones.dto.ObservacionRequest;
import com.raquitich.observaciones.dto.ObservacionResponse;
import com.raquitich.observaciones.model.Observacion;
import com.raquitich.observaciones.model.TipoObservacion;
import com.raquitich.observaciones.repository.ObservacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ObservacionService {

    private final ObservacionRepository observacionRepository;

    public ObservacionService(ObservacionRepository observacionRepository) {
        this.observacionRepository = observacionRepository;
    }

    /**
     * Registrar una nueva observación (solo docentes y directivos).
     * El autorUsername viene del JWT.
     */
    @Transactional
    public ObservacionResponse registrar(ObservacionRequest request, String autorUsername) {
        Observacion observacion = new Observacion();
        observacion.setEstudianteUsername(request.getEstudianteUsername());
        observacion.setAutorUsername(autorUsername);
        observacion.setTipo(request.getTipo());
        observacion.setTitulo(request.getTitulo());
        observacion.setContenido(request.getContenido());
        observacion.setFechaObservacion(request.getFechaObservacion());

        return new ObservacionResponse(observacionRepository.save(observacion));
    }

    /**
     * Modificar una observación existente.
     */
    @Transactional
    public ObservacionResponse actualizar(Long id, ObservacionRequest request) {
        Observacion o = observacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Observación no encontrada"));

        o.setEstudianteUsername(request.getEstudianteUsername());
        o.setTipo(request.getTipo());
        o.setTitulo(request.getTitulo());
        o.setContenido(request.getContenido());
        if (request.getFechaObservacion() != null) {
            o.setFechaObservacion(request.getFechaObservacion());
        }

        return new ObservacionResponse(observacionRepository.save(o));
    }

    /**
     * Ver todas las observaciones (para docentes y directivos).
     */
    public List<ObservacionResponse> listarTodas() {
        return observacionRepository.findAllByOrderByFechaObservacionDesc()
                .stream()
                .map(ObservacionResponse::new)
                .toList();
    }

    /**
     * Ver observaciones de un estudiante específico.
     */
    public List<ObservacionResponse> listarPorEstudiante(String estudianteUsername) {
        return observacionRepository.findByEstudianteUsernameOrderByFechaObservacionDesc(estudianteUsername)
                .stream()
                .map(ObservacionResponse::new)
                .toList();
    }

    /**
     * Ver observaciones de un estudiante filtradas por tipo.
     */
    public List<ObservacionResponse> listarPorEstudianteYTipo(String estudianteUsername, TipoObservacion tipo) {
        return observacionRepository.findByEstudianteUsernameAndTipoOrderByFechaObservacionDesc(
                        estudianteUsername, tipo)
                .stream()
                .map(ObservacionResponse::new)
                .toList();
    }

    /**
     * Ver observaciones registradas por un autor (docente/directivo).
     */
    public List<ObservacionResponse> listarPorAutor(String autorUsername) {
        return observacionRepository.findByAutorUsernameOrderByFechaObservacionDesc(autorUsername)
                .stream()
                .map(ObservacionResponse::new)
                .toList();
    }

    public ObservacionResponse obtenerPorId(Long id) {
        Observacion o = observacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Observación no encontrada"));
        return new ObservacionResponse(o);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!observacionRepository.existsById(id)) {
            throw new RuntimeException("Observación no encontrada");
        }
        observacionRepository.deleteById(id);
    }
}
