package com.raquitich.vida.dto;

import com.raquitich.vida.model.ResumenAcademico;
import java.time.LocalDateTime;

public class ResumenAcademicoResponse {

    private Long id;
    private String estudianteUsername;
    private String titulo;
    private String contenido;
    private String generadoPor;
    private LocalDateTime fechaGeneracion;

    public ResumenAcademicoResponse(ResumenAcademico r) {
        this.id = r.getId();
        this.estudianteUsername = r.getEstudianteUsername();
        this.titulo = r.getTitulo();
        this.contenido = r.getContenido();
        this.generadoPor = r.getGeneradoPor();
        this.fechaGeneracion = r.getFechaGeneracion();
    }

    public Long getId() { return id; }
    public String getEstudianteUsername() { return estudianteUsername; }
    public String getTitulo() { return titulo; }
    public String getContenido() { return contenido; }
    public String getGeneradoPor() { return generadoPor; }
    public LocalDateTime getFechaGeneracion() { return fechaGeneracion; }
}
