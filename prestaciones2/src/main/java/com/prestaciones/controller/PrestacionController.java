package com.prestaciones.controller;

import com.prestaciones.model.Prestacion;
import com.prestaciones.service.PrestacionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prestaciones")
public class PrestacionController {

    private final PrestacionService prestacionService;

    public PrestacionController(PrestacionService prestacionService) {
        this.prestacionService = prestacionService;
    }

    @GetMapping
    public List<Prestacion> listar() {
        return prestacionService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Prestacion> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(prestacionService.buscarPorId(id));
    }

    @GetMapping("/especialidad/{especialidad}")
    public List<Prestacion> listarPorEspecialidad(@PathVariable String especialidad) {
        return prestacionService.listarPorEspecialidad(especialidad);
    }

    @PostMapping
    public ResponseEntity<Prestacion> crear(@RequestBody Prestacion prestacion) {
        return ResponseEntity.status(HttpStatus.CREATED).body(prestacionService.guardar(prestacion));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Prestacion> actualizar(@PathVariable Long id,
                                                  @RequestBody Prestacion prestacion) {
        prestacionService.buscarPorId(id);
        prestacion.setIdPrestacion(id);
        return ResponseEntity.ok(prestacionService.guardar(prestacion));
    }
}
