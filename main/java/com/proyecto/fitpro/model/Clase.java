package com.proyecto.fitpro.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "Clase")
@Data

public class Clase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idClase")
    private Integer idClase;

    @Column(name = "nombre", length = 50)
    private String nombre;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "capacidad")
    private Integer capacidad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Entrenador_idEntrenador")
    private Entrenador entrenador;

    @ManyToMany(mappedBy = "clases", fetch = FetchType.LAZY)
    private List<Cliente> clientes;

    public Clase() {
    }

    public Clase(Integer capacidad, List<Cliente> clientes, String descripcion, Entrenador entrenador, Integer idClase, String nombre) {
        this.capacidad = capacidad;
        this.clientes = clientes;
        this.descripcion = descripcion;
        this.entrenador = entrenador;
        this.idClase = idClase;
        this.nombre = nombre;
    }

    public Integer getIdClase() {
        return idClase;
    }

    public void setIdClase(Integer idClase) {
        this.idClase = idClase;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public Entrenador getEntrenador() {
        return entrenador;
    }

    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }
}
