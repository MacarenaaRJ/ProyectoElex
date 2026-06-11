package com.justiciaSpring.entity;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "tipos_de_expediente")
public class TipoDeExpediente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del tipo es obligatorio")
    private String nombreTipo;

    @NotBlank(message = "La descripcion es obligatoria")
    private String descripcion;

    @NotNull(message = "Borrado es obligatorio")
    private Boolean borrado;

    @OneToMany(mappedBy = "tipoDeExpediente")
    @JsonIgnore
    private List<Expediente> expedientes;

    public TipoDeExpediente() {
    }

    // Constructor con todos los campos
    public TipoDeExpediente(Long id, String nombreTipo, String descripcion, Boolean borrado, List<Expediente> expedientes) {
        this.id = id;
        this.nombreTipo = nombreTipo;
        this.descripcion = descripcion;
        this.borrado = borrado;
        this.expedientes = expedientes;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombreTipo(String nombreTipo) {
        this.nombreTipo = nombreTipo;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setBorrado(Boolean borrado) {
        this.borrado = borrado;
    }

    public void setExpedientes(List<Expediente> expedientes) {
        this.expedientes = expedientes;
    }

    public Long getId() {
        return id;
    }

    public String getNombreTipo() {
        return nombreTipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Boolean getBorrado() {
        return borrado;
    }

    public List<Expediente> getExpedientes() {
        return expedientes;
    }
}
