package com.raquitich.vida.dto;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO que consolida todo el progreso académico de un estudiante.
 */
public class ProgresoEstudianteResponse {

    private String username;
    private String nombre;
    private String email;
    private String carrera;
    private Integer anioIngreso;

    private List<AsignaturaProgresoDTO> asignaturas;

    // Estadísticas calculadas
    private int totalAsignaturas;
    private BigDecimal promedioGeneral;

    public ProgresoEstudianteResponse() {}

    // Getters y Setters

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    public Integer getAnioIngreso() { return anioIngreso; }
    public void setAnioIngreso(Integer anioIngreso) { this.anioIngreso = anioIngreso; }

    public List<AsignaturaProgresoDTO> getAsignaturas() { return asignaturas; }
    public void setAsignaturas(List<AsignaturaProgresoDTO> asignaturas) { this.asignaturas = asignaturas; }

    public int getTotalAsignaturas() { return totalAsignaturas; }
    public void setTotalAsignaturas(int totalAsignaturas) { this.totalAsignaturas = totalAsignaturas; }

    public BigDecimal getPromedioGeneral() { return promedioGeneral; }
    public void setPromedioGeneral(BigDecimal promedioGeneral) { this.promedioGeneral = promedioGeneral; }
}
