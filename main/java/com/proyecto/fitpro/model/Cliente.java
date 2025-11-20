package com.proyecto.fitpro.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "Cliente")
@Data
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCliente")
    private Integer idCliente;

    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Column(name = "apellido", nullable = false, length = 50)
    private String apellido;

    @Column(name = "documento", unique = true, length = 30)
    private String documento;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "direccion", length = 100)
    private String direccion;

    @Column(name = "peso")
    private Double peso;

    @Column(name = "altura")
    private Double altura;

    @Column(name = "edad")
    private Integer edad;

    @Column(name = "genero", length = 20)
    private String genero;

    @Column(name = "objetivo_fitness", length = 100)
    private String objetivoFitness;

    @Column(name = "nivel_actividad", length = 50)
    private String nivelActividad;

    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;

    @OneToMany(mappedBy = "cliente", fetch = FetchType.LAZY)
    private List<Medico> administradores;

    @OneToMany(mappedBy = "cliente", fetch = FetchType.LAZY)
    private List<Rutina> rutinas;

    @OneToMany(mappedBy = "cliente", fetch = FetchType.LAZY)
    private List<Alimentacion> alimentaciones;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "Cliente_has_Clase",
            joinColumns = @JoinColumn(name = "Cliente_idCliente"),
            inverseJoinColumns = @JoinColumn(name = "Clase_idClase")
    )
    private List<Clase> clases;

    // ==========================================
    // MÉTODOS DE LÓGICA DE NEGOCIO (IMC)
    // ==========================================
    public Double calcularIMC() {
        if (peso != null && altura != null && altura > 0) {
            return peso / (altura * altura);
        }
        return null;
    }

    public String obtenerCategoriaIMC() {
        Double imc = calcularIMC();
        if (imc == null) {
            return "No calculado";
        }

        if (imc < 18.5) {
            return "Bajo peso";
        }
        if (imc < 25) {
            return "Peso normal";
        }
        if (imc < 30) {
            return "Sobrepeso";
        }
        return "Obesidad";
    }

    public String getIMCFormateado() {
        Double imc = calcularIMC();
        if (imc == null) {
            return "N/A";
        }
        return String.format("%.2f", imc);
    }

    public Double getPesoIdeal() {
        if (altura != null && altura > 0) {
            return 22.5 * (altura * altura);
        }
        return null;
    }

    public String getPesoIdealFormateado() {
        Double pesoIdeal = getPesoIdeal();
        if (pesoIdeal == null) {
            return "N/A";
        }
        return String.format("%.1f kg", pesoIdeal);
    }

    public String getColorCategoriaIMC() {
        Double imc = calcularIMC();
        if (imc == null) {
            return "#888";
        }

        if (imc < 18.5) {
            return "#f59e0b"; // Naranja - Bajo peso
        }
        if (imc < 25) {
            return "#10b981"; // Verde - Normal
        }
        if (imc < 30) {
            return "#f59e0b"; // Naranja - Sobrepeso
        }
        return "#ef4444"; // Rojo - Obesidad
    }

    // ==========================================
    // GETTERS Y SETTERS MANUALES
    // ==========================================
    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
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

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getObjetivoFitness() {
        return objetivoFitness;
    }

    public void setObjetivoFitness(String objetivoFitness) {
        this.objetivoFitness = objetivoFitness;
    }

    public String getNivelActividad() {
        return nivelActividad;
    }

    public void setNivelActividad(String nivelActividad) {
        this.nivelActividad = nivelActividad;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public List<Medico> getAdministradores() {
        return administradores;
    }

    public void setAdministradores(List<Medico> administradores) {
        this.administradores = administradores;
    }

    public List<Rutina> getRutinas() {
        return rutinas;
    }

    public void setRutinas(List<Rutina> rutinas) {
        this.rutinas = rutinas;
    }

    public List<Alimentacion> getAlimentaciones() {
        return alimentaciones;
    }

    public void setAlimentaciones(List<Alimentacion> alimentaciones) {
        this.alimentaciones = alimentaciones;
    }

 
    public List<Clase> getClases() {
        return clases;
    }

    public void setClases(List<Clase> clases) {
        this.clases = clases;
    }
}
