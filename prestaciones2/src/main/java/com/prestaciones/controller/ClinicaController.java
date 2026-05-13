package com.prestaciones.controller;

import com.prestaciones.model.Clinica;
import com.prestaciones.model.Habitacion;
import com.prestaciones.service.ClinicaService;
import com.prestaciones.service.HabitacionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clinicas")
public class ClinicaController {

    private final ClinicaService clinicaService;
    private final HabitacionService habitacionService;

    public ClinicaController(ClinicaService clinicaService,
                              HabitacionService habitacionService) {
        this.clinicaService    = clinicaService;
        this.habitacionService = habitacionService;
    }

    @GetMapping
    public List<Clinica> listar() {
        return clinicaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Clinica> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(clinicaService.buscarPorId(id));
    }

    @GetMapping("/{id}/habitaciones/disponibles")
    public List<Habitacion> habitacionesDisponibles(@PathVariable Long id) {
        return habitacionService.listarDisponiblesPorClinica(id);
    }

    @PostMapping
    public ResponseEntity<Clinica> crear(@RequestBody Clinica clinica) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clinicaService.guardar(clinica));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Clinica> actualizar(@PathVariable Long id,
                                               @RequestBody Clinica clinica) {
        clinicaService.buscarPorId(id);
        clinica.setIdClinica(id);
        return ResponseEntity.ok(clinicaService.guardar(clinica));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        clinicaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
