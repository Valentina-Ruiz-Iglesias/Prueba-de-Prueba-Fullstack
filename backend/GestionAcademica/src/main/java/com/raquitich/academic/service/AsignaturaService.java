package com.raquitich.academic.service;

import com.raquitich.academic.dto.AsignaturaRequest;
import com.raquitich.academic.dto.AsignaturaResponse;
import com.raquitich.academic.model.Asignatura;
import com.raquitich.academic.repository.AsignaturaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AsignaturaService {

    private final AsignaturaRepository asignaturaRepository;

    public AsignaturaService(AsignaturaRepository asignaturaRepository) {
        this.asignaturaRepository = asignaturaRepository;
    }

    @Transactional
    public AsignaturaResponse crear(AsignaturaRequest request) {
        if (asignaturaRepository.existsByCodigo(request.getCodigo())) {
            throw new RuntimeException("Ya existe una asignatura con el código: " + request.getCodigo());
        }

        Asignatura asignatura = new Asignatura();
        asignatura.setCodigo(request.getCodigo());
        asignatura.setNombre(request.getNombre());
        asignatura.setDescripcion(request.getDescripcion());
        asignatura.setCreditos(request.getCreditos());
        asignatura.setActiva(true);

        return new AsignaturaResponse(asignaturaRepository.save(asignatura));
    }

    public List<AsignaturaResponse> listar() {
        return asignaturaRepository.findByActivaTrue()
                .stream()
                .map(AsignaturaResponse::new)
                .toList();
    }

    public AsignaturaResponse obtenerPorId(Long id) {
        Asignatura a = asignaturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asignatura no encontrada"));
        return new AsignaturaResponse(a);
    }

    @Transactional
    public AsignaturaResponse actualizar(Long id, AsignaturaRequest request) {
        Asignatura a = asignaturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asignatura no encontrada"));

        // Si cambia el código, verificar que no exista otro con el mismo
        if (!a.getCodigo().equals(request.getCodigo())
                && asignaturaRepository.existsByCodigo(request.getCodigo())) {
            throw new RuntimeException("Ya existe una asignatura con el código: " + request.getCodigo());
        }

        a.setCodigo(request.getCodigo());
        a.setNombre(request.getNombre());
        a.setDescripcion(request.getDescripcion());
        a.setCreditos(request.getCreditos());

        return new AsignaturaResponse(asignaturaRepository.save(a));
    }

    @Transactional
    public AsignaturaResponse desactivar(Long id) {
        Asignatura a = asignaturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asignatura no encontrada"));
        a.setActiva(false);
        return new AsignaturaResponse(asignaturaRepository.save(a));
    }
}
