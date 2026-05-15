package com.raquitich.talleres.dto;

import com.raquitich.talleres.model.EstadoTaller;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class TallerRequest {

    @NotBlank(message = "El nombre del taller es obligatorio")
    @Size(max = 150, message = "El nombre no puede superar los 150 caracteres")
    private String nombre;

    @Size(max = 500, message = "La descripción no puede superar los 500 caracteres")
    private String descripcion;

    @NotBlank(message = "El username del docente es obligatorio")
    @Size(max = 50)
    private String docenteUsername;

    @Min(value = 1, message = "El cupo máximo debe ser al menos 1")
    private int cupoMaximo;

    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    @Size(max = 100, message = "El horario no puede superar los 100 caracteres")
    private String horario;

    @Size(max = 50, message = "La sala no puede superar los 50 caracteres")
    private String sala;

    // Getters y Setters

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getDocenteUsername() { return docenteUsername; }
    public void setDocenteUsername(String docenteUsername) { this.docenteUsername = docenteUsername; }

    public int getCupoMaximo() { return cupoMaximo; }
    public void setCupoMaximo(int cupoMaximo) { this.cupoMaximo = cupoMaximo; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }

    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }

    public String getSala() { return sala; }
    public void setSala(String sala) { this.sala = sala; }
}
