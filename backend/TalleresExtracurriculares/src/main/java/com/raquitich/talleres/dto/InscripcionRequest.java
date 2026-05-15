package com.raquitich.talleres.dto;

import jakarta.validation.constraints.*;

public class InscripcionRequest {

    @NotNull(message = "El ID del taller es obligatorio")
    private Long tallerId;

    public Long getTallerId() { return tallerId; }
    public void setTallerId(Long tallerId) { this.tallerId = tallerId; }
}
