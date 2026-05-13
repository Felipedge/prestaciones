package com.prestaciones.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "ejecutivo_isapre",
       uniqueConstraints = @UniqueConstraint(columnNames = {"id_ejecutivo", "id_isapre"}))
public class EjecutivoIsapre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEjecutivoIsapre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_ejecutivo", nullable = false)
    private Ejecutivo ejecutivo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_isapre", nullable = false)
    private Isapre isapre;

    @Column(nullable = false)
    private LocalDate fechaAsignacion = LocalDate.now();

    @Column(length = 20)
    private String estado = "ACTIVO";

    public EjecutivoIsapre() {}

    public Long getIdEjecutivoIsapre() { return idEjecutivoIsapre; }
    public void setIdEjecutivoIsapre(Long idEjecutivoIsapre) { this.idEjecutivoIsapre = idEjecutivoIsapre; }
    public Ejecutivo getEjecutivo() { return ejecutivo; }
    public void setEjecutivo(Ejecutivo ejecutivo) { this.ejecutivo = ejecutivo; }
    public Isapre getIsapre() { return isapre; }
    public void setIsapre(Isapre isapre) { this.isapre = isapre; }
    public LocalDate getFechaAsignacion() { return fechaAsignacion; }
    public void setFechaAsignacion(LocalDate fechaAsignacion) { this.fechaAsignacion = fechaAsignacion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
