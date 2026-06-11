package com.justiciaSpring.DTOs;
import java.util.Date;

import jakarta.persistence.Lob;

public class DocumentoDTO {
    private Long id;
    private String nombre;
    private Date fechaCreacion;
    private String descripcionActuacion; // Descripción de la actuación
    private Boolean borrado;
    @Lob
    private byte[] contenidoBlob;

    // Constructor vacío
    public DocumentoDTO() {
    }

    // Constructor con parámetros
    public DocumentoDTO(Long id, String nombre, Date fechaCreacion, String descripcionActuacion, Boolean borrado, byte[] contenidoBlob) {
        this.id = id;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.descripcionActuacion = descripcionActuacion;
        this.borrado = borrado;
        this.contenidoBlob = contenidoBlob;
    }

    // Getters y setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getDescripcionActuacion() {
        return descripcionActuacion;
    }

    public void setDescripcionActuacion(String descripcionActuacion) {
        this.descripcionActuacion = descripcionActuacion;
    }

    public Boolean getBorrado() {
        return borrado;
    }

    public void setBorrado(Boolean borrado) {
        this.borrado = borrado;
    }

    public byte[] getContenidoBlob() {
        return contenidoBlob;
    }

    public void setContenidoBlob(byte[] contenidoBlob) {
        this.contenidoBlob = contenidoBlob;
    }

    // Puedes agregar aquí cualquier otro método que consideres necesario
}
