package com.raquitich.vida.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * Detalle de una asignatura dentro del progreso del estudiante.
 */
public class AsignaturaProgresoDTO {

    private String asignaturaNombre;
    private String asignaturaCodigo;
    private String seccionCodigo;
    private String docenteUsername;

    private List<Map<String, Object>> calificaciones;
    private BigDecimal promedioAsignatura;

    public AsignaturaProgresoDTO() {}

    // Getters y Setters

    public String getAsignaturaNombre() { return asignaturaNombre; }
    public void setAsignaturaNombre(String asignaturaNombre) { this.asignaturaNombre = asignaturaNombre; }

    public String getAsignaturaCodigo() { return asignaturaCodigo; }
    public void setAsignaturaCodigo(String asignaturaCodigo) { this.asignaturaCodigo = asignaturaCodigo; }

    public String getSeccionCodigo() { return seccionCodigo; }
    public void setSeccionCodigo(String seccionCodigo) { this.seccionCodigo = seccionCodigo; }

    public String getDocenteUsername() { return docenteUsername; }
    public void setDocenteUsername(String docenteUsername) { this.docenteUsername = docenteUsername; }

    public List<Map<String, Object>> getCalificaciones() { return calificaciones; }
    public void setCalificaciones(List<Map<String, Object>> calificaciones) { this.calificaciones = calificaciones; }

    public BigDecimal getPromedioAsignatura() { return promedioAsignatura; }
    public void setPromedioAsignatura(BigDecimal promedioAsignatura) { this.promedioAsignatura = promedioAsignatura; }
}
