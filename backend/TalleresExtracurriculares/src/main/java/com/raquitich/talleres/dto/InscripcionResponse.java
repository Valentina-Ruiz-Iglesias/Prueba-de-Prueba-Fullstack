package com.raquitich.talleres.dto;

import com.raquitich.talleres.model.Inscripcion;
import java.time.LocalDateTime;

public class InscripcionResponse {

    private Long id;
    private Long tallerId;
    private String tallerNombre;
    private String estudianteUsername;
    private boolean activa;
    private LocalDateTime fechaInscripcion;

    public InscripcionResponse(Inscripcion i) {
        this.id = i.getId();
        this.tallerId = i.getTaller().getId();
        this.tallerNombre = i.getTaller().getNombre();
        this.estudianteUsername = i.getEstudianteUsername();
        this.activa = i.isActiva();
        this.fechaInscripcion = i.getFechaInscripcion();
    }

    public Long getId() { return id; }
    public Long getTallerId() { return tallerId; }
    public String getTallerNombre() { return tallerNombre; }
    public String getEstudianteUsername() { return estudianteUsername; }
    public boolean isActiva() { return activa; }
    public LocalDateTime getFechaInscripcion() { return fechaInscripcion; }
}
