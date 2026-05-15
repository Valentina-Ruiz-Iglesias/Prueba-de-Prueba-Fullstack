package com.raquitich.talleres.service;

import com.raquitich.talleres.dto.InscripcionResponse;
import com.raquitich.talleres.model.EstadoTaller;
import com.raquitich.talleres.model.Inscripcion;
import com.raquitich.talleres.model.Taller;
import com.raquitich.talleres.repository.InscripcionRepository;
import com.raquitich.talleres.repository.TallerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InscripcionService {

    private final InscripcionRepository inscripcionRepository;
    private final TallerRepository tallerRepository;

    public InscripcionService(InscripcionRepository inscripcionRepository,
                              TallerRepository tallerRepository) {
        this.inscripcionRepository = inscripcionRepository;
        this.tallerRepository = tallerRepository;
    }

    /**
     * Un estudiante se inscribe en un taller.
     */
    @Transactional
    public InscripcionResponse inscribir(Long tallerId, String estudianteUsername) {
        Taller taller = tallerRepository.findById(tallerId)
                .orElseThrow(() -> new RuntimeException("Taller no encontrado"));

        if (taller.getEstado() != EstadoTaller.ABIERTO) {
            throw new RuntimeException("El taller no está abierto para inscripciones");
        }

        // Verificar que no esté ya inscrito
        inscripcionRepository.findByTallerIdAndEstudianteUsernameAndActivaTrue(tallerId, estudianteUsername)
                .ifPresent(i -> {
                    throw new RuntimeException("Ya estás inscrito en este taller");
                });

        // Verificar cupo
        long inscritos = inscripcionRepository.countByTallerIdAndActivaTrue(tallerId);
        if (inscritos >= taller.getCupoMaximo()) {
            throw new RuntimeException("No hay cupo disponible en este taller");
        }

        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setTaller(taller);
        inscripcion.setEstudianteUsername(estudianteUsername);
        inscripcion.setActiva(true);

        return new InscripcionResponse(inscripcionRepository.save(inscripcion));
    }

    /**
     * Listar estudiantes inscritos en un taller (para docentes y directivos).
     */
    public List<InscripcionResponse> listarPorTaller(Long tallerId) {
        return inscripcionRepository.findByTallerIdAndActivaTrue(tallerId)
                .stream()
                .map(InscripcionResponse::new)
                .toList();
    }

    /**
     * Listar talleres en los que un estudiante está inscrito.
     */
    public List<InscripcionResponse> listarPorEstudiante(String estudianteUsername) {
        return inscripcionRepository.findByEstudianteUsernameAndActivaTrue(estudianteUsername)
                .stream()
                .map(InscripcionResponse::new)
                .toList();
    }

    /**
     * Cancelar inscripción de un estudiante.
     */
    @Transactional
    public InscripcionResponse cancelar(Long inscripcionId) {
        Inscripcion i = inscripcionRepository.findById(inscripcionId)
                .orElseThrow(() -> new RuntimeException("Inscripción no encontrada"));

        if (!i.isActiva()) {
            throw new RuntimeException("La inscripción ya está cancelada");
        }

        i.setActiva(false);
        return new InscripcionResponse(inscripcionRepository.save(i));
    }
}
