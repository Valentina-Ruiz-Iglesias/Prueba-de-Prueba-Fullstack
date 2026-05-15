package com.raquitich.talleres.dto;

import com.raquitich.talleres.model.EstadoTaller;
import com.raquitich.talleres.model.Taller;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class TallerResponse {

    private Long id;
    private String nombre;
    private String descripcion;
    private String docenteUsername;
    private int cupoMaximo;
    private int inscritos;
    private EstadoTaller estado;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String horario;
    private String sala;
    private LocalDateTime creadoEn;

    public TallerResponse(Taller t, int inscritos) {
        this.id = t.getId();
        this.nombre = t.getNombre();
        this.descripcion = t.getDescripcion();
        this.docenteUsername = t.getDocenteUsername();
        this.cupoMaximo = t.getCupoMaximo();
        this.inscritos = inscritos;
        this.estado = t.getEstado();
        this.fechaInicio = t.getFechaInicio();
        this.fechaFin = t.getFechaFin();
        this.horario = t.getHorario();
        this.sala = t.getSala();
        this.creadoEn = t.getCreadoEn();
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getDocenteUsername() { return docenteUsername; }
    public int getCupoMaximo() { return cupoMaximo; }
    public int getInscritos() { return inscritos; }
    public EstadoTaller getEstado() { return estado; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public String getHorario() { return horario; }
    public String getSala() { return sala; }
    public LocalDateTime getCreadoEn() { return creadoEn; }
}
