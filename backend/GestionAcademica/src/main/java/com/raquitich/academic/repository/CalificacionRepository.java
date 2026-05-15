package com.raquitich.academic.repository;

import com.raquitich.academic.model.Calificacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CalificacionRepository extends JpaRepository<Calificacion, Long> {
    List<Calificacion> findByMatriculaId(Long matriculaId);
    List<Calificacion> findByMatriculaSeccionId(Long seccionId);
}
