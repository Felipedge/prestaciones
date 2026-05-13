package com.prestaciones.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

@Entity
@Table(name = "ciudad")
public class Ciudad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_region", nullable = false)
    private Region region;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String nombre;

    @OneToMany(mappedBy = "ciudad", cascade = CascadeType.ALL)
    private List<Comuna> comunas;

    public Ciudad() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Region getRegion() { return region; }
    public void setRegion(Region region) { this.region = region; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public List<Comuna> getComunas() { return comunas; }
    public void setComunas(List<Comuna> comunas) { this.comunas = comunas; }
}
