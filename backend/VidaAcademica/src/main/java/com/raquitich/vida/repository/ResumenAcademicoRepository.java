package com.raquitich.vida.repository;

import com.raquitich.vida.model.ResumenAcademico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResumenAcademicoRepository extends JpaRepository<ResumenAcademico, Long> {
    List<ResumenAcademico> findByEstudianteUsernameOrderByFechaGeneracionDesc(String estudianteUsername);
    List<ResumenAcademico> findAllByOrderByFechaGeneracionDesc();
}
