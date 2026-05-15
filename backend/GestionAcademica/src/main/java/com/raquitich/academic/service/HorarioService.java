package com.raquitich.academic.service;

import com.raquitich.academic.dto.HorarioRequest;
import com.raquitich.academic.dto.HorarioResponse;
import com.raquitich.academic.model.Horario;
import com.raquitich.academic.model.Seccion;
import com.raquitich.academic.repository.HorarioRepository;
import com.raquitich.academic.repository.SeccionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class HorarioService {

    private final HorarioRepository horarioRepository;
    private final SeccionRepository seccionRepository;

    public HorarioService(HorarioRepository horarioRepository,
                          SeccionRepository seccionRepository) {
        this.horarioRepository = horarioRepository;
        this.seccionRepository = seccionRepository;
    }

    @Transactional
    public HorarioResponse crear(HorarioRequest request) {
        Seccion seccion = seccionRepository.findById(request.getSeccionId())
                .orElseThrow(() -> new RuntimeException("Sección no encontrada"));

        if (request.getHoraFin().isBefore(request.getHoraInicio()) ||
            request.getHoraFin().equals(request.getHoraInicio())) {
            throw new RuntimeException("La hora de fin debe ser posterior a la hora de inicio");
        }

        // Verificar solapamiento de horarios en la misma sección y día
        List<Horario> existentes = horarioRepository
                .findBySeccionIdAndDiaSemana(request.getSeccionId(), request.getDiaSemana());

        for (Horario h : existentes) {
            boolean seSuperpone = request.getHoraInicio().isBefore(h.getHoraFin())
                    && request.getHoraFin().isAfter(h.getHoraInicio());
            if (seSuperpone) {
                throw new RuntimeException("El horario se superpone con otro bloque existente en la misma sección y día");
            }
        }

        Horario horario = new Horario();
        horario.setSeccion(seccion);
        horario.setDiaSemana(request.getDiaSemana());
        horario.setHoraInicio(request.getHoraInicio());
        horario.setHoraFin(request.getHoraFin());
        horario.setSala(request.getSala());

        return new HorarioResponse(horarioRepository.save(horario));
    }

    public List<HorarioResponse> listarPorSeccion(Long seccionId) {
        return horarioRepository.findBySeccionId(seccionId)
                .stream()
                .map(HorarioResponse::new)
                .toList();
    }

    @Transactional
    public HorarioResponse actualizar(Long id, HorarioRequest request) {
        Horario h = horarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Horario no encontrado"));

        Seccion seccion = seccionRepository.findById(request.getSeccionId())
                .orElseThrow(() -> new RuntimeException("Sección no encontrada"));

        if (request.getHoraFin().isBefore(request.getHoraInicio()) ||
            request.getHoraFin().equals(request.getHoraInicio())) {
            throw new RuntimeException("La hora de fin debe ser posterior a la hora de inicio");
        }

        h.setSeccion(seccion);
        h.setDiaSemana(request.getDiaSemana());
        h.setHoraInicio(request.getHoraInicio());
        h.setHoraFin(request.getHoraFin());
        h.setSala(request.getSala());

        return new HorarioResponse(horarioRepository.save(h));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!horarioRepository.existsById(id)) {
            throw new RuntimeException("Horario no encontrado");
        }
        horarioRepository.deleteById(id);
    }
}
