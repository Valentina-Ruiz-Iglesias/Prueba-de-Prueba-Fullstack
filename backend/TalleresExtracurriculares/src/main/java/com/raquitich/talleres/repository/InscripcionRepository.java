package com.raquitich.talleres.repository;

import com.raquitich.talleres.model.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {
    List<Inscripcion> findByTallerIdAndActivaTrue(Long tallerId);
    List<Inscripcion> findByEstudianteUsernameAndActivaTrue(String estudianteUsername);
    Optional<Inscripcion> findByTallerIdAndEstudianteUsernameAndActivaTrue(Long tallerId, String estudianteUsername);
    long countByTallerIdAndActivaTrue(Long tallerId);
}
