package com.proyecto.fitpro.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "Entrenador")
@Data
public class Entrenador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idEntrenador")
    private Integer idEntrenador;

    @Column(name = "nombre", length = 50)
    private String nombre;

    @Column(name = "especialidad", length = 50)
    private String especialidad;

    @Column(name = "horario", length = 50)
    private String horario;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @OneToMany(mappedBy = "entrenador", fetch = FetchType.LAZY)
    private List<Clase> clases;

    public Entrenador() {
    }

    public Entrenador(List<Clase> clases, String email, String especialidad, String horario, Integer idEntrenador, String nombre, String telefono) {
        this.clases = clases;
        this.email = email;
        this.especialidad = especialidad;
        this.horario = horario;
        this.idEntrenador = idEntrenador;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public Integer getIdEntrenador() {
        return idEntrenador;
    }

    public void setIdEntrenador(Integer idEntrenador) {
        this.idEntrenador = idEntrenador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public List<Clase> getClases() {
        return clases;
    }

    public void setClases(List<Clase> clases) {
        this.clases = clases;
    }
}
