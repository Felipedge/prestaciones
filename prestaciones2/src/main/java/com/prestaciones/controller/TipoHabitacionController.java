package com.prestaciones.controller;

import com.prestaciones.model.TipoHabitacion;
import com.prestaciones.service.TipoHabitacionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tipos-habitacion")
public class TipoHabitacionController {

    private final TipoHabitacionService tipoHabitacionService;

    public TipoHabitacionController(TipoHabitacionService tipoHabitacionService) {
        this.tipoHabitacionService = tipoHabitacionService;
    }

    @GetMapping
    public List<TipoHabitacion> listar() {
        return tipoHabitacionService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoHabitacion> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(tipoHabitacionService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<TipoHabitacion> crear(@RequestBody TipoHabitacion tipo) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tipoHabitacionService.guardar(tipo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoHabitacion> actualizar(@PathVariable Long id,
                                                      @RequestBody TipoHabitacion tipo) {
        tipoHabitacionService.buscarPorId(id);
        tipo.setIdTipoHabitacion(id);
        return ResponseEntity.ok(tipoHabitacionService.guardar(tipo));
    }
}
