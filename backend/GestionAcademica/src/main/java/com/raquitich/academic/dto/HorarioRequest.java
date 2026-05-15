package com.raquitich.academic.dto;

import com.raquitich.academic.model.DiaSemana;
import jakarta.validation.constraints.*;
import java.time.LocalTime;

public class HorarioRequest {

    @NotNull(message = "El ID de sección es obligatorio")
    private Long seccionId;

    @NotNull(message = "El día de la semana es obligatorio")
    private DiaSemana diaSemana;

    @NotNull(message = "La hora de inicio es obligatoria")
    private LocalTime horaInicio;

    @NotNull(message = "La hora de fin es obligatoria")
    private LocalTime horaFin;

    @Size(max = 50, message = "La sala no puede superar los 50 caracteres")
    private String sala;

    public Long getSeccionId() { return seccionId; }
    public void setSeccionId(Long seccionId) { this.seccionId = seccionId; }

    public DiaSemana getDiaSemana() { return diaSemana; }
    public void setDiaSemana(DiaSemana diaSemana) { this.diaSemana = diaSemana; }

    public LocalTime getHoraInicio() { return horaInicio; }
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }

    public LocalTime getHoraFin() { return horaFin; }
    public void setHoraFin(LocalTime horaFin) { this.horaFin = horaFin; }

    public String getSala() { return sala; }
    public void setSala(String sala) { this.sala = sala; }
}
