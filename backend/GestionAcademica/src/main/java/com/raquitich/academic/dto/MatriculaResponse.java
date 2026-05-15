package com.raquitich.academic.dto;

import com.raquitich.academic.model.EstadoMatricula;
import com.raquitich.academic.model.Matricula;
import java.time.LocalDate;

public class MatriculaResponse {

    private Long id;
    private Long seccionId;
    private String seccionCodigo;
    private String asignaturaNombre;
    private String estudianteUsername;
    private LocalDate fechaMatricula;
    private EstadoMatricula estado;

    public MatriculaResponse(Matricula m) {
        this.id = m.getId();
        this.seccionId = m.getSeccion().getId();
        this.seccionCodigo = m.getSeccion().getCodigo();
        this.asignaturaNombre = m.getSeccion().getAsignatura().getNombre();
        this.estudianteUsername = m.getEstudianteUsername();
        this.fechaMatricula = m.getFechaMatricula();
        this.estado = m.getEstado();
    }

    public Long getId() { return id; }
    public Long getSeccionId() { return seccionId; }
    public String getSeccionCodigo() { return seccionCodigo; }
    public String getAsignaturaNombre() { return asignaturaNombre; }
    public String getEstudianteUsername() { return estudianteUsername; }
    public LocalDate getFechaMatricula() { return fechaMatricula; }
    public EstadoMatricula getEstado() { return estado; }
}
