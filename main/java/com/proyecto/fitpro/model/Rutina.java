package com.proyecto.fitpro.model;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "Rutina")
@Data

public class Rutina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRutina")
    private Integer idRutina;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCliente")
    private Cliente cliente;

    @Column(name = "nombre", length = 50)
    private String nombre;

    @Column(name = "objetivo", length = 100)
    private String objetivo;

    @Column(name = "nivel", length = 50)
    private String nivel;

    public Rutina() {
    }

    public Rutina(Cliente cliente, Integer idRutina, String nivel, String nombre, String objetivo) {
        this.cliente = cliente;
        this.idRutina = idRutina;
        this.nivel = nivel;
        this.nombre = nombre;
        this.objetivo = objetivo;
    }

    public Integer getIdRutina() {
        return idRutina;
    }

    public void setIdRutina(Integer idRutina) {
        this.idRutina = idRutina;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
}
