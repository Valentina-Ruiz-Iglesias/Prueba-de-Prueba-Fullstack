package com.raquitich.talleres.repository;

import com.raquitich.talleres.model.EstadoTaller;
import com.raquitich.talleres.model.Taller;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TallerRepository extends JpaRepository<Taller, Long> {
    List<Taller> findByEstado(EstadoTaller estado);
    List<Taller> findByDocenteUsername(String docenteUsername);
}
