package com.justiciaSpring.DTOs;

import java.util.Date;

public class ExpedienteDto {

    private Long id;

    private String numeroExpediente;

    private Date fechaInicio;

    private Long tipoDeExpediente; // ID del tipo de expediente

    private String nombreExpediente;

    private String estado;

    private Boolean borrado;

    private Date fechaFinalizacion;

    public ExpedienteDto() {}

    public ExpedienteDto(Long id, String numeroExpediente, Date fechaInicio, String nombreExpediente, Long tipoDeExpediente, String estado,
            Boolean borrado, Date fechaFinalizacion) {
        this.id = id;
        this.numeroExpediente = numeroExpediente;
        this.fechaInicio = fechaInicio;
        this.tipoDeExpediente = tipoDeExpediente;
        this.estado = estado;
        this.borrado = borrado;
        this.fechaFinalizacion = fechaFinalizacion;
        this.nombreExpediente = nombreExpediente;
    }

    public Date getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public void setFechaFinalizacion(Date fechaFinalizacion) {
        this.fechaFinalizacion = fechaFinalizacion;
    }

    public String getNumeroExpediente() {
        return numeroExpediente;
    }
    public void setNumeroExpediente(String numeroExpediente) {
        this.numeroExpediente = numeroExpediente;
    }
    public Date getFechaInicio() {
        return fechaInicio;
    }
    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }
    public Long getTipoDeExpediente() {
        return tipoDeExpediente;
    }
    public void setTipoDeExpediente(Long tipoDeExpediente) {
        this.tipoDeExpediente = tipoDeExpediente;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public Boolean getBorrado() {
        return borrado;
    }
    public void setBorrado(Boolean borrado) {
        this.borrado = borrado;
    }

    
    public String getNombreExpediente() {
        return nombreExpediente;
    }

    public void setNombreExpediente(String nombreExpediente) {
        this.nombreExpediente = nombreExpediente;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
