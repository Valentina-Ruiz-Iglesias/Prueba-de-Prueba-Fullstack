package com.raquitich.academic.dto;

import jakarta.validation.constraints.*;

public class SeccionRequest {

    @NotBlank(message = "El código de sección es obligatorio")
    @Size(max = 20, message = "El código no puede superar los 20 caracteres")
    private String codigo;

    @NotNull(message = "El ID de asignatura es obligatorio")
    private Long asignaturaId;

    @NotBlank(message = "El username del docente es obligatorio")
    @Size(max = 50, message = "El username del docente no puede superar los 50 caracteres")
    private String docenteUsername;

    @Min(value = 2000, message = "El año no es válido")
    @Max(value = 2100, message = "El año no es válido")
    private int anio;

    @Min(value = 1, message = "El semestre debe ser 1 o 2")
    @Max(value = 2, message = "El semestre debe ser 1 o 2")
    private int semestre;

    @Min(value = 1, message = "El cupo máximo debe ser al menos 1")
    private int cupoMaximo;

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public Long getAsignaturaId() { return asignaturaId; }
    public void setAsignaturaId(Long asignaturaId) { this.asignaturaId = asignaturaId; }

    public String getDocenteUsername() { return docenteUsername; }
    public void setDocenteUsername(String docenteUsername) { this.docenteUsername = docenteUsername; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public int getSemestre() { return semestre; }
    public void setSemestre(int semestre) { this.semestre = semestre; }

    public int getCupoMaximo() { return cupoMaximo; }
    public void setCupoMaximo(int cupoMaximo) { this.cupoMaximo = cupoMaximo; }
}
