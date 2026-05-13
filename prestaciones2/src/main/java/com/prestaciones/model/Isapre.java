package com.prestaciones.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "isapre")
public class Isapre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "rut_isapre", nullable = false, unique = true, length = 12)
    private String rutIsapre;

    @NotBlank
    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(name = "codigo_regulador", length = 20)
    private String codigoRegulador;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_comuna")
    private Comuna comuna;

    @Column(name = "telefono_contacto", length = 20)
    private String telefonoContacto;

    public Isapre() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRutIsapre() { return rutIsapre; }
    public void setRutIsapre(String rutIsapre) { this.rutIsapre = rutIsapre; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCodigoRegulador() { return codigoRegulador; }
    public void setCodigoRegulador(String codigoRegulador) { this.codigoRegulador = codigoRegulador; }
    public Comuna getComuna() { return comuna; }
    public void setComuna(Comuna comuna) { this.comuna = comuna; }
    public String getTelefonoContacto() { return telefonoContacto; }
    public void setTelefonoContacto(String telefonoContacto) { this.telefonoContacto = telefonoContacto; }
}
