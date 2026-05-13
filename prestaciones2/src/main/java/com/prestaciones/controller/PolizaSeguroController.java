package com.prestaciones.controller;

import com.prestaciones.model.PolizaSeguro;
import com.prestaciones.service.PolizaSeguroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/polizas-seguro")
public class PolizaSeguroController {

    private final PolizaSeguroService polizaService;

    public PolizaSeguroController(PolizaSeguroService polizaService) {
        this.polizaService = polizaService;
    }

    @GetMapping("/paciente/{idPaciente}")
    public List<PolizaSeguro> listarPorPaciente(@PathVariable Long idPaciente) {
        return polizaService.listarPorPaciente(idPaciente);
    }

    @GetMapping("/paciente/{idPaciente}/vigentes")
    public List<PolizaSeguro> listarVigentesPorPaciente(@PathVariable Long idPaciente) {
        return polizaService.listarVigentesPorPaciente(idPaciente);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PolizaSeguro> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(polizaService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<PolizaSeguro> crear(@RequestBody PolizaSeguro poliza) {
        return ResponseEntity.status(HttpStatus.CREATED).body(polizaService.guardar(poliza));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PolizaSeguro> actualizar(@PathVariable Long id,
                                                    @RequestBody PolizaSeguro poliza) {
        polizaService.buscarPorId(id);
        poliza.setIdPoliza(id);
        return ResponseEntity.ok(polizaService.guardar(poliza));
    }
}
