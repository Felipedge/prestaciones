package com.prestaciones.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "pago")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPago;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cuenta", nullable = false)
    private DetalleCuenta detalleCuenta;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal montoPagado;

    @Column(nullable = false)
    private LocalDate fechaPago = LocalDate.now();

    @Column(length = 50)
    private String medioPago;

    @Column(length = 100)
    private String numeroComprobante;

    @Column(length = 20)
    private String estado = "COMPLETADO";

    public Pago() {}

    public Long getIdPago() { return idPago; }
    public void setIdPago(Long idPago) { this.idPago = idPago; }
    public DetalleCuenta getDetalleCuenta() { return detalleCuenta; }
    public void setDetalleCuenta(DetalleCuenta detalleCuenta) { this.detalleCuenta = detalleCuenta; }
    public BigDecimal getMontoPagado() { return montoPagado; }
    public void setMontoPagado(BigDecimal montoPagado) { this.montoPagado = montoPagado; }
    public LocalDate getFechaPago() { return fechaPago; }
    public void setFechaPago(LocalDate fechaPago) { this.fechaPago = fechaPago; }
    public String getMedioPago() { return medioPago; }
    public void setMedioPago(String medioPago) { this.medioPago = medioPago; }
    public String getNumeroComprobante() { return numeroComprobante; }
    public void setNumeroComprobante(String numeroComprobante) { this.numeroComprobante = numeroComprobante; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
