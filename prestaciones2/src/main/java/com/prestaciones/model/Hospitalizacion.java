package com.prestaciones.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "hospitalizacion")
public class Hospitalizacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idHospitalizacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_paciente", nullable = false)
    private Paciente paciente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_clinica", nullable = false)
    private Clinica clinica;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_habitacion", nullable = false)
    private Habitacion habitacion;

    @Column(nullable = false)
    private LocalDate fechaIngreso;

    private LocalDate fechaAlta;

    private Integer diasCama = 0;

    @Column(length = 500)
    private String diagnosticoIngreso;

    @Column(length = 500)
    private String diagnosticoEgreso;

    @Column(length = 20)
    private String estado = "EN_CURSO";

    public Hospitalizacion() {}

    public Long getIdHospitalizacion() { return idHospitalizacion; }
    public void setIdHospitalizacion(Long idHospitalizacion) { this.idHospitalizacion = idHospitalizacion; }
    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
    public Clinica getClinica() { return clinica; }
    public void setClinica(Clinica clinica) { this.clinica = clinica; }
    public Habitacion getHabitacion() { return habitacion; }
    public void setHabitacion(Habitacion habitacion) { this.habitacion = habitacion; }
    public LocalDate getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(LocalDate fechaIngreso) { this.fechaIngreso = fechaIngreso; }
    public LocalDate getFechaAlta() { return fechaAlta; }
    public void setFechaAlta(LocalDate fechaAlta) { this.fechaAlta = fechaAlta; }
    public Integer getDiasCama() { return diasCama; }
    public void setDiasCama(Integer diasCama) { this.diasCama = diasCama; }
    public String getDiagnosticoIngreso() { return diagnosticoIngreso; }
    public void setDiagnosticoIngreso(String diagnosticoIngreso) { this.diagnosticoIngreso = diagnosticoIngreso; }
    public String getDiagnosticoEgreso() { return diagnosticoEgreso; }
    public void setDiagnosticoEgreso(String diagnosticoEgreso) { this.diagnosticoEgreso = diagnosticoEgreso; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
