package com.raquitich.academic.dto;

import com.raquitich.academic.model.Seccion;

public class SeccionResponse {

    private Long id;
    private String codigo;
    private Long asignaturaId;
    private String asignaturaNombre;
    private String asignaturaCodigo;
    private String docenteUsername;
    private int anio;
    private int semestre;
    private int cupoMaximo;
    private boolean activa;

    public SeccionResponse(Seccion s) {
        this.id = s.getId();
        this.codigo = s.getCodigo();
        this.asignaturaId = s.getAsignatura().getId();
        this.asignaturaNombre = s.getAsignatura().getNombre();
        this.asignaturaCodigo = s.getAsignatura().getCodigo();
        this.docenteUsername = s.getDocenteUsername();
        this.anio = s.getAnio();
        this.semestre = s.getSemestre();
        this.cupoMaximo = s.getCupoMaximo();
        this.activa = s.isActiva();
    }

    public Long getId() { return id; }
    public String getCodigo() { return codigo; }
    public Long getAsignaturaId() { return asignaturaId; }
    public String getAsignaturaNombre() { return asignaturaNombre; }
    public String getAsignaturaCodigo() { return asignaturaCodigo; }
    public String getDocenteUsername() { return docenteUsername; }
    public int getAnio() { return anio; }
    public int getSemestre() { return semestre; }
    public int getCupoMaximo() { return cupoMaximo; }
    public boolean isActiva() { return activa; }
}
