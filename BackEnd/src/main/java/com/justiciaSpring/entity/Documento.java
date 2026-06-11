package com.justiciaSpring.entity;
import java.util.Date;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "documentos")
public class Documento {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private Date fechaCreacion;

    @Lob
    @Column(name = "contenido_blob", columnDefinition = "MEDIUMBLOB")
    private byte[] contenidoBlob;

    private Boolean borrado;

    @ManyToOne
    @JoinColumn(name = "actuacion_id")
    private Actuacion actuacion;

    public Documento() {
        
    }

    // Constructor con todos los campos
    public Documento(Long id, String nombre, Date fechaCreacion, byte[] contenidoBlob, Long actuacionId, Boolean borrado, Actuacion actuacion) {
        this.id = id;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.contenidoBlob = contenidoBlob;
        this.borrado = borrado;
        this.actuacion = actuacion;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public void setContenidoBlob(byte[] contenidoBlob) {
        this.contenidoBlob = contenidoBlob;
    }

    public void setBorrado(Boolean borrado) {
        this.borrado = borrado;
    }

    public void setActuacion(Actuacion actuacion) {
        this.actuacion = actuacion;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public byte[] getContenidoBlob() {
        return contenidoBlob;
    }

    public Boolean getBorrado() {
        return borrado;
    }

    public Actuacion getActuacion() {
        return actuacion;
    }
}
