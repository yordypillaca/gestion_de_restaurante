package com.ypillaca.gestion_de_restaurante.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "mesa")
public class Mesa {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idMesa")
    private Long idMesa;
    
    @NotBlank(message = "El número de mesa es obligatorio")
    @Column(name = "numero", unique = true, nullable = false)
    private String numero;
    
    @NotNull(message = "La capacidad es obligatoria")
    @Min(value = 1, message = "La capacidad debe ser mayor a 0")
    @Column(name = "capacidad", nullable = false)
    private Integer capacidad;
    
    @NotNull(message = "El estado es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoMesa estado;
    
    public enum EstadoMesa {
        DISPONIBLE, OCUPADA, RESERVADA, MANTENIMIENTO
    }
    
    // Constructores
    public Mesa() {
        this.estado = EstadoMesa.DISPONIBLE;
    }
    
    public Mesa(String numero, Integer capacidad, EstadoMesa estado) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.estado = estado;
    }
    
    // Getters y Setters
    public Long getIdMesa() {
        return idMesa;
    }
    
    public void setIdMesa(Long idMesa) {
        this.idMesa = idMesa;
    }
    
    public String getNumero() {
        return numero;
    }
    
    public void setNumero(String numero) {
        this.numero = numero;
    }
    
    public Integer getCapacidad() {
        return capacidad;
    }
    
    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }
    
    public EstadoMesa getEstado() {
        return estado;
    }
    
    public void setEstado(EstadoMesa estado) {
        this.estado = estado;
    }
}

