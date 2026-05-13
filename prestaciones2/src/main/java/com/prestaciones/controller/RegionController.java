package com.prestaciones.controller;

import com.prestaciones.model.Region;
import com.prestaciones.service.RegionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/regiones")
public class RegionController {

    private final RegionService regionService;

    public RegionController(RegionService regionService) {
        this.regionService = regionService;
    }

    @GetMapping
    public List<Region> listar() {
        return regionService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Region> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(regionService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Region> crear(@RequestBody Region region) {
        return ResponseEntity.status(HttpStatus.CREATED).body(regionService.guardar(region));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Region> actualizar(@PathVariable Long id, @RequestBody Region region) {
        regionService.buscarPorId(id);
        region.setIdRegion(id);
        return ResponseEntity.ok(regionService.guardar(region));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        regionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
