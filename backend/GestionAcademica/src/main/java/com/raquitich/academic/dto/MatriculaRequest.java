package com.raquitich.academic.dto;

import jakarta.validation.constraints.*;

public class MatriculaRequest {

    @NotNull(message = "El ID de sección es obligatorio")
    private Long seccionId;

    @NotBlank(message = "El username del estudiante es obligatorio")
    @Size(max = 50, message = "El username no puede superar los 50 caracteres")
    private String estudianteUsername;

    public Long getSeccionId() { return seccionId; }
    public void setSeccionId(Long seccionId) { this.seccionId = seccionId; }

    public String getEstudianteUsername() { return estudianteUsername; }
    public void setEstudianteUsername(String estudianteUsername) { this.estudianteUsername = estudianteUsername; }
}
