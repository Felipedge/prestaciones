package com.prestaciones.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "afiliacion_isapre")
public class AfiliacionIsapre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAfiliacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_paciente", nullable = false)
    private Paciente paciente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_isapre", nullable = false)
    private Isapre isapre;

    @Column(nullable = false, unique = true, length = 50)
    private String numeroContrato;

    @Column(nullable = false)
    private LocalDate fechaInicio;

    private LocalDate fechaTermino;

    @Column(length = 100)
    private String plan;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal porcentajeCobertura;

    public AfiliacionIsapre() {}

    public Long getIdAfiliacion() { return idAfiliacion; }
    public void setIdAfiliacion(Long idAfiliacion) { this.idAfiliacion = idAfiliacion; }
    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
    public Isapre getIsapre() { return isapre; }
    public void setIsapre(Isapre isapre) { this.isapre = isapre; }
    public String getNumeroContrato() { return numeroContrato; }
    public void setNumeroContrato(String numeroContrato) { this.numeroContrato = numeroContrato; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
    public LocalDate getFechaTermino() { return fechaTermino; }
    public void setFechaTermino(LocalDate fechaTermino) { this.fechaTermino = fechaTermino; }
    public String getPlan() { return plan; }
    public void setPlan(String plan) { this.plan = plan; }
    public BigDecimal getPorcentajeCobertura() { return porcentajeCobertura; }
    public void setPorcentajeCobertura(BigDecimal porcentajeCobertura) { this.porcentajeCobertura = porcentajeCobertura; }
}
