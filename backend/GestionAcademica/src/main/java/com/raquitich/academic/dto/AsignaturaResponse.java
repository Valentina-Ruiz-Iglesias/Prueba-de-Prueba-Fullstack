package com.raquitich.academic.dto;

import com.raquitich.academic.model.Asignatura;

public class AsignaturaResponse {

    private Long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private int creditos;
    private boolean activa;

    public AsignaturaResponse(Asignatura a) {
        this.id = a.getId();
        this.codigo = a.getCodigo();
        this.nombre = a.getNombre();
        this.descripcion = a.getDescripcion();
        this.creditos = a.getCreditos();
        this.activa = a.isActiva();
    }

    public Long getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public int getCreditos() { return creditos; }
    public boolean isActiva() { return activa; }
}
