package com.prestaciones.controller;

import com.prestaciones.model.Comuna;
import com.prestaciones.service.ComunaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comunas")
public class ComunaController {

    private final ComunaService comunaService;

    public ComunaController(ComunaService comunaService) {
        this.comunaService = comunaService;
    }

    @GetMapping
    public List<Comuna> listar() {
        return comunaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Comuna> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(comunaService.buscarPorId(id));
    }

    @GetMapping("/ciudad/{idCiudad}")
    public List<Comuna> listarPorCiudad(@PathVariable Long idCiudad) {
        return comunaService.listarPorCiudad(idCiudad);
    }

    @PostMapping
    public ResponseEntity<Comuna> crear(@RequestBody Comuna comuna) {
        return ResponseEntity.status(HttpStatus.CREATED).body(comunaService.guardar(comuna));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Comuna> actualizar(@PathVariable Long id, @RequestBody Comuna comuna) {
        comunaService.buscarPorId(id);
        comuna.setIdComuna(id);
        return ResponseEntity.ok(comunaService.guardar(comuna));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        comunaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
