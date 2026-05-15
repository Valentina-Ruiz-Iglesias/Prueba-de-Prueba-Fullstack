package com.raquitich.academic.dto;

import com.raquitich.academic.model.Calificacion;
import java.math.BigDecimal;
import java.time.LocalDate;

public class CalificacionResponse {

    private Long id;
    private Long matriculaId;
    private String estudianteUsername;
    private String tipo;
    private String descripcion;
    private BigDecimal nota;
    private LocalDate fecha;

    public CalificacionResponse(Calificacion c) {
        this.id = c.getId();
        this.matriculaId = c.getMatricula().getId();
        this.estudianteUsername = c.getMatricula().getEstudianteUsername();
        this.tipo = c.getTipo();
        this.descripcion = c.getDescripcion();
        this.nota = c.getNota();
        this.fecha = c.getFecha();
    }

    public Long getId() { return id; }
    public Long getMatriculaId() { return matriculaId; }
    public String getEstudianteUsername() { return estudianteUsername; }
    public String getTipo() { return tipo; }
    public String getDescripcion() { return descripcion; }
    public BigDecimal getNota() { return nota; }
    public LocalDate getFecha() { return fecha; }
}
