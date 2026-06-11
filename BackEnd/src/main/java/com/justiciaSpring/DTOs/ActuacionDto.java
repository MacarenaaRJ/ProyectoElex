package com.justiciaSpring.DTOs;

import java.util.Date;

public class ActuacionDto {
    
    private Long id;
    private Date fechaActuacion;
    private String descripcion;
    private Boolean borrado;
    private String numeroExpediente; // Agregado para representar el número del expediente

    public ActuacionDto() {}

    // Constructor
    public ActuacionDto(Long id, Date fechaActuacion, String descripcion, Boolean borrado, String numeroExpediente) {
        this.id = id;
        this.fechaActuacion = fechaActuacion;
        this.descripcion = descripcion;
        this.borrado = borrado;
        this.numeroExpediente = numeroExpediente;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getFechaActuacion() {
        return fechaActuacion;
    }

    public void setFechaActuacion(Date fechaActuacion) {
        this.fechaActuacion = fechaActuacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getBorrado() {
        return borrado;
    }

    public void setBorrado(Boolean borrado) {
        this.borrado = borrado;
    }

    public String getNumeroExpediente() {
        return numeroExpediente;
    }

    public void setNumeroExpediente(String numeroExpediente) {
        this.numeroExpediente = numeroExpediente;
    }
}
