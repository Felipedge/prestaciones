package com.prestaciones.controller;

import com.prestaciones.model.Isapre;
import com.prestaciones.service.IsapreService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/isapres")
public class IsapreController {

    private final IsapreService isapreService;

    public IsapreController(IsapreService isapreService) {
        this.isapreService = isapreService;
    }

    @GetMapping
    public List<Isapre> listar() {
        return isapreService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Isapre> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(isapreService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Isapre> crear(@RequestBody Isapre isapre) {
        return ResponseEntity.status(HttpStatus.CREATED).body(isapreService.guardar(isapre));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Isapre> actualizar(@PathVariable Long id, @RequestBody Isapre isapre) {
        isapreService.buscarPorId(id);
        isapre.setIdIsapre(id);
        return ResponseEntity.ok(isapreService.guardar(isapre));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        isapreService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
