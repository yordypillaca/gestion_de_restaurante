package com.ypillaca.gestion_de_restaurante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bitacora")
public class Bitacora {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idBitacora")
    private Long idBitacora;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idUsuario", nullable = false)
    private Usuario usuario;
    
    @Column(name = "accion", nullable = false, length = 500)
    private String accion;
    
    @Column(name = "fechaHora", nullable = false)
    private LocalDateTime fechaHora;
    
    @Column(name = "entidad", length = 50)
    private String entidad;
    
    @Column(name = "idEntidad")
    private Long idEntidad;
    
    // Constructores
    public Bitacora() {
        this.fechaHora = LocalDateTime.now();
    }
    
    public Bitacora(Usuario usuario, String accion, String entidad, Long idEntidad) {
        this.usuario = usuario;
        this.accion = accion;
        this.entidad = entidad;
        this.idEntidad = idEntidad;
        this.fechaHora = LocalDateTime.now();
    }
    
    // Getters y Setters
    public Long getIdBitacora() {
        return idBitacora;
    }
    
    public void setIdBitacora(Long idBitacora) {
        this.idBitacora = idBitacora;
    }
    
    public Usuario getUsuario() {
        return usuario;
    }
    
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
    public String getAccion() {
        return accion;
    }
    
    public void setAccion(String accion) {
        this.accion = accion;
    }
    
    public LocalDateTime getFechaHora() {
        return fechaHora;
    }
    
    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }
    
    public String getEntidad() {
        return entidad;
    }
    
    public void setEntidad(String entidad) {
        this.entidad = entidad;
    }
    
    public Long getIdEntidad() {
        return idEntidad;
    }
    
    public void setIdEntidad(Long idEntidad) {
        this.idEntidad = idEntidad;
    }
}

