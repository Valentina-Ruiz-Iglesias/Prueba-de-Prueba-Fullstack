package com.raquitich.academic.repository;

import com.raquitich.academic.model.Seccion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SeccionRepository extends JpaRepository<Seccion, Long> {
    Optional<Seccion> findByCodigo(String codigo);
    boolean existsByCodigo(String codigo);
    List<Seccion> findByActivaTrue();
    List<Seccion> findByAsignaturaIdAndActivaTrue(Long asignaturaId);
    List<Seccion> findByDocenteUsernameAndActivaTrue(String docenteUsername);
}
