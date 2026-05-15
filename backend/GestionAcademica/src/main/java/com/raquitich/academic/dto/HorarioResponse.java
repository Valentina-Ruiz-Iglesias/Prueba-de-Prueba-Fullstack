package com.raquitich.academic.dto;

import com.raquitich.academic.model.DiaSemana;
import com.raquitich.academic.model.Horario;
import java.time.LocalTime;

public class HorarioResponse {

    private Long id;
    private Long seccionId;
    private String seccionCodigo;
    private DiaSemana diaSemana;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private String sala;

    public HorarioResponse(Horario h) {
        this.id = h.getId();
        this.seccionId = h.getSeccion().getId();
        this.seccionCodigo = h.getSeccion().getCodigo();
        this.diaSemana = h.getDiaSemana();
        this.horaInicio = h.getHoraInicio();
        this.horaFin = h.getHoraFin();
        this.sala = h.getSala();
    }

    public Long getId() { return id; }
    public Long getSeccionId() { return seccionId; }
    public String getSeccionCodigo() { return seccionCodigo; }
    public DiaSemana getDiaSemana() { return diaSemana; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public LocalTime getHoraFin() { return horaFin; }
    public String getSala() { return sala; }
}
