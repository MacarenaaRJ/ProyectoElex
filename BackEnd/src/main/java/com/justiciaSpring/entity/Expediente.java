package com.justiciaSpring.entity;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Expediente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "El numero de expediente es obligatorio")
    private String numeroExpediente;

    @NotNull(message = "La fecha de inicio es obligatoria")
    private Date fechaInicio;

    private Date fechaFinalizacion;

    @ManyToOne
    @JoinColumn(name = "tipo_expediente_id", nullable = false)
    @NotNull(message = "El tipo de expediente es obligatorio")
    private TipoDeExpediente tipoDeExpediente;

    @NotBlank(message = "El estado es obligatorio")
    private String estado;

    @NotNull(message = "Borrado es obligatoria")
    private Boolean borrado;

    @OneToMany(mappedBy = "expediente")
    @JsonIgnore
    private List<Actuacion> actuaciones;

    public Expediente() {}

    public Expediente(Long id, String numeroExpediente, Date fechaInicio, Date fechaFinalizacion, TipoDeExpediente tipoDeExpediente, String estado, Boolean borrado, List<Actuacion> actuaciones) {
        this.id = id;
        this.numeroExpediente = numeroExpediente;
        this.fechaInicio = fechaInicio;
        this.fechaFinalizacion = fechaFinalizacion;
        this.tipoDeExpediente = tipoDeExpediente;
        this.estado = estado;
        this.borrado = borrado;
        this.actuaciones = actuaciones;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getNumeroExpediente() {
        return numeroExpediente;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public Date getFechaFinalizacion() {
        return fechaFinalizacion;
    }

    public TipoDeExpediente getTipoDeExpediente() {
        return tipoDeExpediente;
    }

    public String getEstado() {
        return estado;
    }

    public Boolean getBorrado() {
        return borrado;
    }

    public List<Actuacion> getActuaciones() {
        return actuaciones;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setNumeroExpediente(String numeroExpediente) {
        this.numeroExpediente = numeroExpediente;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public void setFechaFinalizacion(Date fechaFinalizacion) {
        this.fechaFinalizacion = fechaFinalizacion;
    }

    public void setTipoExpedienteId(TipoDeExpediente tipoDeExpediente) {
        this.tipoDeExpediente = tipoDeExpediente;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setBorrado(Boolean borrado) {
        this.borrado = borrado;
    }

    public void setActuaciones(List<Actuacion> actuaciones) {
        this.actuaciones = actuaciones;
    }
}
