package com.prestaciones.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "poliza_seguro")
public class PolizaSeguro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPoliza;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_paciente", nullable = false)
    private Paciente paciente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_seguro", nullable = false)
    private Seguro seguro;

    @Column(nullable = false, unique = true, length = 50)
    private String numeroPoliza;

    @Column(nullable = false)
    private LocalDate fechaInicio;

    private LocalDate fechaVencimiento;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal montoTopeCobertura;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal porcentajeCobertura;

    @Column(length = 20)
    private String estado = "VIGENTE";

    public PolizaSeguro() {}

    public Long getIdPoliza() { return idPoliza; }
    public void setIdPoliza(Long idPoliza) { this.idPoliza = idPoliza; }
    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
    public Seguro getSeguro() { return seguro; }
    public void setSeguro(Seguro seguro) { this.seguro = seguro; }
    public String getNumeroPoliza() { return numeroPoliza; }
    public void setNumeroPoliza(String numeroPoliza) { this.numeroPoliza = numeroPoliza; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }
    public BigDecimal getMontoTopeCobertura() { return montoTopeCobertura; }
    public void setMontoTopeCobertura(BigDecimal montoTopeCobertura) { this.montoTopeCobertura = montoTopeCobertura; }
    public BigDecimal getPorcentajeCobertura() { return porcentajeCobertura; }
    public void setPorcentajeCobertura(BigDecimal porcentajeCobertura) { this.porcentajeCobertura = porcentajeCobertura; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
