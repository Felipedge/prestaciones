package com.prestaciones.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "ejecutivo_seguro",
       uniqueConstraints = @UniqueConstraint(columnNames = {"id_ejecutivo", "id_seguro"}))
public class EjecutivoSeguro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEjecutivoSeguro;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_ejecutivo", nullable = false)
    private Ejecutivo ejecutivo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_seguro", nullable = false)
    private Seguro seguro;

    @Column(nullable = false)
    private LocalDate fechaAsignacion = LocalDate.now();

    @Column(length = 20)
    private String estado = "ACTIVO";

    public EjecutivoSeguro() {}

    public Long getIdEjecutivoSeguro() { return idEjecutivoSeguro; }
    public void setIdEjecutivoSeguro(Long idEjecutivoSeguro) { this.idEjecutivoSeguro = idEjecutivoSeguro; }
    public Ejecutivo getEjecutivo() { return ejecutivo; }
    public void setEjecutivo(Ejecutivo ejecutivo) { this.ejecutivo = ejecutivo; }
    public Seguro getSeguro() { return seguro; }
    public void setSeguro(Seguro seguro) { this.seguro = seguro; }
    public LocalDate getFechaAsignacion() { return fechaAsignacion; }
    public void setFechaAsignacion(LocalDate fechaAsignacion) { this.fechaAsignacion = fechaAsignacion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
