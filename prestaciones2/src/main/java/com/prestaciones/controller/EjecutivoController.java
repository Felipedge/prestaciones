package com.prestaciones.controller;

import com.prestaciones.model.Ejecutivo;
import com.prestaciones.service.EjecutivoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ejecutivos")
public class EjecutivoController {

    private final EjecutivoService ejecutivoService;

    public EjecutivoController(EjecutivoService ejecutivoService) {
        this.ejecutivoService = ejecutivoService;
    }

    @GetMapping
    public List<Ejecutivo> listar() {
        return ejecutivoService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ejecutivo> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(ejecutivoService.buscarPorId(id));
    }

    @GetMapping("/tipo/{tipo}")
    public List<Ejecutivo> listarPorTipo(@PathVariable String tipo) {
        return ejecutivoService.listarPorTipo(tipo);
    }

    @PostMapping
    public ResponseEntity<Ejecutivo> crear(@RequestBody Ejecutivo ejecutivo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ejecutivoService.guardar(ejecutivo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ejecutivo> actualizar(@PathVariable Long id,
                                                 @RequestBody Ejecutivo ejecutivo) {
        ejecutivoService.buscarPorId(id);
        ejecutivo.setIdEjecutivo(id);
        return ResponseEntity.ok(ejecutivoService.guardar(ejecutivo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        ejecutivoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
