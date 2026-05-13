package com.prestaciones.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ejecutivo")
public class Ejecutivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEjecutivo;

    @Column(nullable = false, unique = true, length = 12)
    private String rutEjecutivo;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String apellido;

    @Column(length = 150)
    private String email;

    @Column(nullable = false, length = 20)
    private String tipoEjecutivo;

    @Column(length = 100)
    private String cargo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_comuna")
    private Comuna comuna;

    public Ejecutivo() {}

    public Long getIdEjecutivo() { return idEjecutivo; }
    public void setIdEjecutivo(Long idEjecutivo) { this.idEjecutivo = idEjecutivo; }
    public String getRutEjecutivo() { return rutEjecutivo; }
    public void setRutEjecutivo(String rutEjecutivo) { this.rutEjecutivo = rutEjecutivo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTipoEjecutivo() { return tipoEjecutivo; }
    public void setTipoEjecutivo(String tipoEjecutivo) { this.tipoEjecutivo = tipoEjecutivo; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public Comuna getComuna() { return comuna; }
    public void setComuna(Comuna comuna) { this.comuna = comuna; }
}
