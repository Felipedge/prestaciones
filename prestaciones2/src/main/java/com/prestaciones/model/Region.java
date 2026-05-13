package com.prestaciones.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

@Entity
@Table(name = "region")
public class Region {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "codigo_region", unique = true, nullable = false, length = 10)
    private String codigoRegion;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String nombre;

    @OneToMany(mappedBy = "region", cascade = CascadeType.ALL)
    private List<Ciudad> ciudades;

    public Region() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigoRegion() { return codigoRegion; }
    public void setCodigoRegion(String codigoRegion) { this.codigoRegion = codigoRegion; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public List<Ciudad> getCiudades() { return ciudades; }
    public void setCiudades(List<Ciudad> ciudades) { this.ciudades = ciudades; }
}
