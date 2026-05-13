package com.prestaciones.controller;

import com.prestaciones.model.Ciudad;
import com.prestaciones.service.CiudadService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ciudades")
public class CiudadController {

    private final CiudadService ciudadService;

    public CiudadController(CiudadService ciudadService) {
        this.ciudadService = ciudadService;
    }

    @GetMapping
    public List<Ciudad> listar() {
        return ciudadService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ciudad> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(ciudadService.buscarPorId(id));
    }

    @GetMapping("/region/{idRegion}")
    public List<Ciudad> listarPorRegion(@PathVariable Long idRegion) {
        return ciudadService.listarPorRegion(idRegion);
    }

    @PostMapping
    public ResponseEntity<Ciudad> crear(@RequestBody Ciudad ciudad) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ciudadService.guardar(ciudad));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ciudad> actualizar(@PathVariable Long id, @RequestBody Ciudad ciudad) {
        ciudadService.buscarPorId(id);
        ciudad.setIdCiudad(id);
        return ResponseEntity.ok(ciudadService.guardar(ciudad));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        ciudadService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
