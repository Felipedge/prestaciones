package com.prestaciones.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "habitacion", uniqueConstraints = @UniqueConstraint(columnNames = {"id_clinica","numero_habitacion"}))
public class Habitacion {

    public enum Estado { DISPONIBLE, OCUPADA, MANTENCION }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_clinica", nullable = false)
    private Clinica clinica;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_habitacion", nullable = false)
    private TipoHabitacion tipoHabitacion;

    @NotBlank
    @Column(name = "numero_habitacion", nullable = false, length = 10)
    private String numeroHabitacion;

    private Integer piso;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Estado estado = Estado.DISPONIBLE;

    public Habitacion() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Clinica getClinica() { return clinica; }
    public void setClinica(Clinica clinica) { this.clinica = clinica; }
    public TipoHabitacion getTipoHabitacion() { return tipoHabitacion; }
    public void setTipoHabitacion(TipoHabitacion t) { this.tipoHabitacion = t; }
    public String getNumeroHabitacion() { return numeroHabitacion; }
    public void setNumeroHabitacion(String n) { this.numeroHabitacion = n; }
    public Integer getPiso() { return piso; }
    public void setPiso(Integer piso) { this.piso = piso; }
    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }
}
