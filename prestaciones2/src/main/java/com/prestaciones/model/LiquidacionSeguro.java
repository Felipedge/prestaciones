package com.prestaciones.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "liquidacion_seguro")
public class LiquidacionSeguro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLiquidacionSeguro;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cuenta", nullable = false)
    private DetalleCuenta detalleCuenta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_ejecutivo_seguro", nullable = false)
    private EjecutivoSeguro ejecutivoSeguro;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_poliza", nullable = false)
    private PolizaSeguro poliza;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal montoCubierto;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal porcentajeAplicado;

    @Column(nullable = false)
    private LocalDate fechaLiquidacion = LocalDate.now();

    @Column(length = 20)
    private String estado = "APROBADA";

    @Column(length = 500)
    private String observaciones;

    public LiquidacionSeguro() {}

    public Long getIdLiquidacionSeguro() { return idLiquidacionSeguro; }
    public void setIdLiquidacionSeguro(Long idLiquidacionSeguro) { this.idLiquidacionSeguro = idLiquidacionSeguro; }
    public DetalleCuenta getDetalleCuenta() { return detalleCuenta; }
    public void setDetalleCuenta(DetalleCuenta detalleCuenta) { this.detalleCuenta = detalleCuenta; }
    public EjecutivoSeguro getEjecutivoSeguro() { return ejecutivoSeguro; }
    public void setEjecutivoSeguro(EjecutivoSeguro ejecutivoSeguro) { this.ejecutivoSeguro = ejecutivoSeguro; }
    public PolizaSeguro getPoliza() { return poliza; }
    public void setPoliza(PolizaSeguro poliza) { this.poliza = poliza; }
    public BigDecimal getMontoCubierto() { return montoCubierto; }
    public void setMontoCubierto(BigDecimal montoCubierto) { this.montoCubierto = montoCubierto; }
    public BigDecimal getPorcentajeAplicado() { return porcentajeAplicado; }
    public void setPorcentajeAplicado(BigDecimal porcentajeAplicado) { this.porcentajeAplicado = porcentajeAplicado; }
    public LocalDate getFechaLiquidacion() { return fechaLiquidacion; }
    public void setFechaLiquidacion(LocalDate fechaLiquidacion) { this.fechaLiquidacion = fechaLiquidacion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
