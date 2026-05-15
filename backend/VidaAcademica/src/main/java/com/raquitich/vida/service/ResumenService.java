package com.raquitich.vida.service;

import com.raquitich.vida.dto.ResumenAcademicoRequest;
import com.raquitich.vida.dto.ResumenAcademicoResponse;
import com.raquitich.vida.model.ResumenAcademico;
import com.raquitich.vida.repository.ResumenAcademicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ResumenService {

    private final ResumenAcademicoRepository resumenRepository;

    public ResumenService(ResumenAcademicoRepository resumenRepository) {
        this.resumenRepository = resumenRepository;
    }

    @Transactional
    public ResumenAcademicoResponse crear(ResumenAcademicoRequest request, String generadoPor) {
        ResumenAcademico resumen = new ResumenAcademico();
        resumen.setEstudianteUsername(request.getEstudianteUsername());
        resumen.setTitulo(request.getTitulo());
        resumen.setContenido(request.getContenido());
        resumen.setGeneradoPor(generadoPor);

        return new ResumenAcademicoResponse(resumenRepository.save(resumen));
    }

    public List<ResumenAcademicoResponse> listarPorEstudiante(String estudianteUsername) {
        return resumenRepository.findByEstudianteUsernameOrderByFechaGeneracionDesc(estudianteUsername)
                .stream()
                .map(ResumenAcademicoResponse::new)
                .toList();
    }

    public List<ResumenAcademicoResponse> listarTodos() {
        return resumenRepository.findAllByOrderByFechaGeneracionDesc()
                .stream()
                .map(ResumenAcademicoResponse::new)
                .toList();
    }

    @Transactional
    public void eliminar(Long id) {
        if (!resumenRepository.existsById(id)) {
            throw new RuntimeException("Resumen no encontrado");
        }
        resumenRepository.deleteById(id);
    }
}
