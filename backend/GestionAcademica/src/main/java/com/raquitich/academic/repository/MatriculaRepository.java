package com.raquitich.academic.repository;

import com.raquitich.academic.model.EstadoMatricula;
import com.raquitich.academic.model.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    List<Matricula> findBySeccionIdAndEstado(Long seccionId, EstadoMatricula estado);
    List<Matricula> findByEstudianteUsernameAndEstado(String estudianteUsername, EstadoMatricula estado);
    Optional<Matricula> findBySeccionIdAndEstudianteUsernameAndEstado(
            Long seccionId, String estudianteUsername, EstadoMatricula estado);
    long countBySeccionIdAndEstado(Long seccionId, EstadoMatricula estado);
}
