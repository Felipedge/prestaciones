package com.prestaciones.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "detalle_prestacion_hosp")
public class DetallePrestacionHosp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDetalle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_hospitalizacion", nullable = false)
    private Hospitalizacion hospitalizacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_prestacion", nullable = false)
    private Prestacion prestacion;

    @Column(nullable = false)
    private Integer cantidad = 1;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal valorUnitario;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal valorTotal;

    @Column(nullable = false)
    private LocalDate fechaRealizacion;

    public DetallePrestacionHosp() {}

    public Long getIdDetalle() { return idDetalle; }
    public void setIdDetalle(Long idDetalle) { this.idDetalle = idDetalle; }
    public Hospitalizacion getHospitalizacion() { return hospitalizacion; }
    public void setHospitalizacion(Hospitalizacion hospitalizacion) { this.hospitalizacion = hospitalizacion; }
    public Prestacion getPrestacion() { return prestacion; }
    public void setPrestacion(Prestacion prestacion) { this.prestacion = prestacion; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    public BigDecimal getValorUnitario() { return valorUnitario; }
    public void setValorUnitario(BigDecimal valorUnitario) { this.valorUnitario = valorUnitario; }
    public BigDecimal getValorTotal() { return valorTotal; }
    public void setValorTotal(BigDecimal valorTotal) { this.valorTotal = valorTotal; }
    public LocalDate getFechaRealizacion() { return fechaRealizacion; }
    public void setFechaRealizacion(LocalDate fechaRealizacion) { this.fechaRealizacion = fechaRealizacion; }
}
