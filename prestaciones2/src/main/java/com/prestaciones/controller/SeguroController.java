package com.prestaciones.controller;

import com.prestaciones.model.Seguro;
import com.prestaciones.service.SeguroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/seguros")
public class SeguroController {

    private final SeguroService seguroService;

    public SeguroController(SeguroService seguroService) {
        this.seguroService = seguroService;
    }

    @GetMapping
    public List<Seguro> listar() {
        return seguroService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Seguro> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(seguroService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Seguro> crear(@RequestBody Seguro seguro) {
        return ResponseEntity.status(HttpStatus.CREATED).body(seguroService.guardar(seguro));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Seguro> actualizar(@PathVariable Long id, @RequestBody Seguro seguro) {
        seguroService.buscarPorId(id);
        seguro.setIdSeguro(id);
        return ResponseEntity.ok(seguroService.guardar(seguro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        seguroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
