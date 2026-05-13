package com.prestaciones.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "liquidacion_isapre")
public class LiquidacionIsapre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLiquidacionIsapre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cuenta", nullable = false)
    private DetalleCuenta detalleCuenta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_ejecutivo_isapre", nullable = false)
    private EjecutivoIsapre ejecutivoIsapre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_afiliacion", nullable = false)
    private AfiliacionIsapre afiliacion;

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

    public LiquidacionIsapre() {}

    public Long getIdLiquidacionIsapre() { return idLiquidacionIsapre; }
    public void setIdLiquidacionIsapre(Long idLiquidacionIsapre) { this.idLiquidacionIsapre = idLiquidacionIsapre; }
    public DetalleCuenta getDetalleCuenta() { return detalleCuenta; }
    public void setDetalleCuenta(DetalleCuenta detalleCuenta) { this.detalleCuenta = detalleCuenta; }
    public EjecutivoIsapre getEjecutivoIsapre() { return ejecutivoIsapre; }
    public void setEjecutivoIsapre(EjecutivoIsapre ejecutivoIsapre) { this.ejecutivoIsapre = ejecutivoIsapre; }
    public AfiliacionIsapre getAfiliacion() { return afiliacion; }
    public void setAfiliacion(AfiliacionIsapre afiliacion) { this.afiliacion = afiliacion; }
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
