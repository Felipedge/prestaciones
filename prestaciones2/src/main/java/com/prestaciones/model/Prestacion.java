package com.prestaciones.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "prestacion")
public class Prestacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPrestacion;

    @Column(nullable = false, unique = true, length = 20)
    private String codigoFonasa;

    @Column(nullable = false, length = 250)
    private String descripcion;

    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal valorBase;

    @Column(length = 100)
    private String especialidad;

    @Column(length = 50)
    private String tipoPrestacion;

    public Prestacion() {}

    public Long getIdPrestacion() { return idPrestacion; }
    public void setIdPrestacion(Long idPrestacion) { this.idPrestacion = idPrestacion; }
    public String getCodigoFonasa() { return codigoFonasa; }
    public void setCodigoFonasa(String codigoFonasa) { this.codigoFonasa = codigoFonasa; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public BigDecimal getValorBase() { return valorBase; }
    public void setValorBase(BigDecimal valorBase) { this.valorBase = valorBase; }
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public String getTipoPrestacion() { return tipoPrestacion; }
    public void setTipoPrestacion(String tipoPrestacion) { this.tipoPrestacion = tipoPrestacion; }
}
