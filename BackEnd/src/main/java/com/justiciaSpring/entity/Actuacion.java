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
import jakarta.persistence.Table;

@Entity
@Table(name = "actuaciones")
public class Actuacion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Date fechaActuacion;

    private String descripcion;

    private Boolean borrado;

    @OneToMany(mappedBy = "actuacion")
    @JsonIgnore
    private List<Documento> documentos;

    @ManyToOne
    @JoinColumn(name = "expediente_id")
    private Expediente expediente;

    public Actuacion() {}

    // Constructor con todos los campos
    public Actuacion(Long id, Date fechaActuacion, String descripcion, Long expedienteId, Boolean borrado, List<Documento> documentos, Expediente expediente) {
        this.id = id;
        this.fechaActuacion = fechaActuacion;
        this.descripcion = descripcion;
        this.borrado = borrado;
        this.documentos = documentos;
        this.expediente = expediente;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public Date getFechaActuacion() {
        return fechaActuacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Boolean getBorrado() {
        return borrado;
    }

    public List<Documento> getDocumentos() {
        return documentos;
    }

    public Expediente getExpediente() {
        return expediente;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setFechaActuacion(Date fechaActuacion) {
        this.fechaActuacion = fechaActuacion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setBorrado(Boolean borrado) {
        this.borrado = borrado;
    }

    public void setDocumentos(List<Documento> documentos) {
        this.documentos = documentos;
    }

    public void setExpediente(Expediente expediente) {
        this.expediente = expediente;
    }
}
