package com.prestaciones.controller;

import com.prestaciones.model.AfiliacionIsapre;
import com.prestaciones.service.AfiliacionIsapreService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/afiliaciones-isapre")
public class AfiliacionIsapreController {

    private final AfiliacionIsapreService afiliacionService;

    public AfiliacionIsapreController(AfiliacionIsapreService afiliacionService) {
        this.afiliacionService = afiliacionService;
    }

    @GetMapping("/paciente/{idPaciente}")
    public List<AfiliacionIsapre> listarPorPaciente(@PathVariable Long idPaciente) {
        return afiliacionService.listarPorPaciente(idPaciente);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AfiliacionIsapre> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(afiliacionService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<AfiliacionIsapre> crear(@RequestBody AfiliacionIsapre afiliacion) {
        return ResponseEntity.status(HttpStatus.CREATED).body(afiliacionService.guardar(afiliacion));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AfiliacionIsapre> actualizar(@PathVariable Long id,
                                                        @RequestBody AfiliacionIsapre afiliacion) {
        afiliacionService.buscarPorId(id);
        afiliacion.setIdAfiliacion(id);
        return ResponseEntity.ok(afiliacionService.guardar(afiliacion));
    }
}
