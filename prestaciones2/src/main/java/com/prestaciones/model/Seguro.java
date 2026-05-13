package com.prestaciones.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "seguro")
public class Seguro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "rut_seguro", nullable = false, unique = true, length = 12)
    private String rutSeguro;

    @NotBlank
    @Column(name = "nombre_compania", nullable = false, length = 150)
    private String nombreCompania;

    @Column(name = "numero_poliza_base", length = 50)
    private String numeroPolizaBase;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_comuna")
    private Comuna comuna;

    @Column(name = "telefono_contacto", length = 20)
    private String telefonoContacto;

    public Seguro() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRutSeguro() { return rutSeguro; }
    public void setRutSeguro(String rutSeguro) { this.rutSeguro = rutSeguro; }
    public String getNombreCompania() { return nombreCompania; }
    public void setNombreCompania(String nombreCompania) { this.nombreCompania = nombreCompania; }
    public String getNumeroPolizaBase() { return numeroPolizaBase; }
    public void setNumeroPolizaBase(String numeroPolizaBase) { this.numeroPolizaBase = numeroPolizaBase; }
    public Comuna getComuna() { return comuna; }
    public void setComuna(Comuna comuna) { this.comuna = comuna; }
    public String getTelefonoContacto() { return telefonoContacto; }
    public void setTelefonoContacto(String telefonoContacto) { this.telefonoContacto = telefonoContacto; }
}
