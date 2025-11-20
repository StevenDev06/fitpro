package com.proyecto.fitpro.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Alimentacion")
@Data

public class Alimentacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAlimentacion")
    private Integer idAlimentacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCliente")
    private Cliente cliente;

    @Column(name = "tipo_comida", length = 50)
    private String tipoComida;

    @Column(name = "calorias")
    private Integer calorias;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    public Alimentacion() {
    }

    public Alimentacion(Integer calorias, Cliente cliente, String descripcion, Integer idAlimentacion, String tipoComida) {
        this.calorias = calorias;
        this.cliente = cliente;
        this.descripcion = descripcion;
        this.idAlimentacion = idAlimentacion;
        this.tipoComida = tipoComida;
    }

    public Integer getIdAlimentacion() {
        return idAlimentacion;
    }

    public void setIdAlimentacion(Integer idAlimentacion) {
        this.idAlimentacion = idAlimentacion;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getTipoComida() {
        return tipoComida;
    }

    public void setTipoComida(String tipoComida) {
        this.tipoComida = tipoComida;
    }

    public Integer getCalorias() {
        return calorias;
    }

    public void setCalorias(Integer calorias) {
        this.calorias = calorias;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
