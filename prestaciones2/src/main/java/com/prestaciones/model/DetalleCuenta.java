package com.prestaciones.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "detalle_cuenta")
public class DetalleCuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCuenta;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_hospitalizacion", nullable = false, unique = true)
    private Hospitalizacion hospitalizacion;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal subtotalPrestaciones = BigDecimal.ZERO;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal subtotalDiasCama = BigDecimal.ZERO;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal subtotalHabitacion = BigDecimal.ZERO;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal totalBruto = BigDecimal.ZERO;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal coberturaIsapre = BigDecimal.ZERO;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal coberturaSeguro = BigDecimal.ZERO;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal totalPaciente = BigDecimal.ZERO;

    @Column(nullable = false)
    private LocalDate fechaEmision = LocalDate.now();

    @Column(length = 20)
    private String estado = "PENDIENTE";

    public DetalleCuenta() {}

    public Long getIdCuenta() { return idCuenta; }
    public void setIdCuenta(Long idCuenta) { this.idCuenta = idCuenta; }
    public Hospitalizacion getHospitalizacion() { return hospitalizacion; }
    public void setHospitalizacion(Hospitalizacion hospitalizacion) { this.hospitalizacion = hospitalizacion; }
    public BigDecimal getSubtotalPrestaciones() { return subtotalPrestaciones; }
    public void setSubtotalPrestaciones(BigDecimal subtotalPrestaciones) { this.subtotalPrestaciones = subtotalPrestaciones; }
    public BigDecimal getSubtotalDiasCama() { return subtotalDiasCama; }
    public void setSubtotalDiasCama(BigDecimal subtotalDiasCama) { this.subtotalDiasCama = subtotalDiasCama; }
    public BigDecimal getSubtotalHabitacion() { return subtotalHabitacion; }
    public void setSubtotalHabitacion(BigDecimal subtotalHabitacion) { this.subtotalHabitacion = subtotalHabitacion; }
    public BigDecimal getTotalBruto() { return totalBruto; }
    public void setTotalBruto(BigDecimal totalBruto) { this.totalBruto = totalBruto; }
    public BigDecimal getCoberturaIsapre() { return coberturaIsapre; }
    public void setCoberturaIsapre(BigDecimal coberturaIsapre) { this.coberturaIsapre = coberturaIsapre; }
    public BigDecimal getCoberturaSeguro() { return coberturaSeguro; }
    public void setCoberturaSeguro(BigDecimal coberturaSeguro) { this.coberturaSeguro = coberturaSeguro; }
    public BigDecimal getTotalPaciente() { return totalPaciente; }
    public void setTotalPaciente(BigDecimal totalPaciente) { this.totalPaciente = totalPaciente; }
    public LocalDate getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDate fechaEmision) { this.fechaEmision = fechaEmision; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
