package com.raquitich.talleres.service;

import com.raquitich.talleres.dto.TallerRequest;
import com.raquitich.talleres.dto.TallerResponse;
import com.raquitich.talleres.model.EstadoTaller;
import com.raquitich.talleres.model.Taller;
import com.raquitich.talleres.repository.InscripcionRepository;
import com.raquitich.talleres.repository.TallerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TallerService {

    private final TallerRepository tallerRepository;
    private final InscripcionRepository inscripcionRepository;

    public TallerService(TallerRepository tallerRepository,
                         InscripcionRepository inscripcionRepository) {
        this.tallerRepository = tallerRepository;
        this.inscripcionRepository = inscripcionRepository;
    }

    @Transactional
    public TallerResponse crear(TallerRequest request) {
        Taller taller = new Taller();
        taller.setNombre(request.getNombre());
        taller.setDescripcion(request.getDescripcion());
        taller.setDocenteUsername(request.getDocenteUsername());
        taller.setCupoMaximo(request.getCupoMaximo());
        taller.setEstado(EstadoTaller.ABIERTO);
        taller.setFechaInicio(request.getFechaInicio());
        taller.setFechaFin(request.getFechaFin());
        taller.setHorario(request.getHorario());
        taller.setSala(request.getSala());

        Taller guardado = tallerRepository.save(taller);
        return new TallerResponse(guardado, 0);
    }

    public List<TallerResponse> listarTodos() {
        return tallerRepository.findAll().stream()
                .map(t -> new TallerResponse(t, contarInscritos(t.getId())))
                .toList();
    }

    public List<TallerResponse> listarDisponibles() {
        return tallerRepository.findByEstado(EstadoTaller.ABIERTO).stream()
                .map(t -> new TallerResponse(t, contarInscritos(t.getId())))
                .toList();
    }

    public TallerResponse obtenerPorId(Long id) {
        Taller t = tallerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Taller no encontrado"));
        return new TallerResponse(t, contarInscritos(t.getId()));
    }

    @Transactional
    public TallerResponse actualizar(Long id, TallerRequest request) {
        Taller t = tallerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Taller no encontrado"));

        t.setNombre(request.getNombre());
        t.setDescripcion(request.getDescripcion());
        t.setDocenteUsername(request.getDocenteUsername());
        t.setCupoMaximo(request.getCupoMaximo());
        t.setFechaInicio(request.getFechaInicio());
        t.setFechaFin(request.getFechaFin());
        t.setHorario(request.getHorario());
        t.setSala(request.getSala());

        Taller guardado = tallerRepository.save(t);
        return new TallerResponse(guardado, contarInscritos(t.getId()));
    }

    @Transactional
    public TallerResponse cerrar(Long id) {
        Taller t = tallerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Taller no encontrado"));
        t.setEstado(EstadoTaller.CERRADO);
        return new TallerResponse(tallerRepository.save(t), contarInscritos(t.getId()));
    }

    @Transactional
    public TallerResponse cancelar(Long id) {
        Taller t = tallerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Taller no encontrado"));
        t.setEstado(EstadoTaller.CANCELADO);
        return new TallerResponse(tallerRepository.save(t), contarInscritos(t.getId()));
    }

    private int contarInscritos(Long tallerId) {
        return (int) inscripcionRepository.countByTallerIdAndActivaTrue(tallerId);
    }
}
