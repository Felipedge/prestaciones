package com.prestaciones.controller;

import com.prestaciones.model.EjecutivoSeguro;
import com.prestaciones.model.LiquidacionSeguro;
import com.prestaciones.service.EjecutivoSeguroService;
import com.prestaciones.service.LiquidacionSeguroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ejecutivos-seguro")
public class EjecutivoSeguroController {

    private final EjecutivoSeguroService ejecutivoSeguroService;
    private final LiquidacionSeguroService liquidacionSeguroService;

    public EjecutivoSeguroController(EjecutivoSeguroService ejecutivoSeguroService,
                                      LiquidacionSeguroService liquidacionSeguroService) {
        this.ejecutivoSeguroService   = ejecutivoSeguroService;
        this.liquidacionSeguroService = liquidacionSeguroService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<EjecutivoSeguro> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(ejecutivoSeguroService.buscarPorId(id));
    }

    @GetMapping("/seguro/{idSeguro}/activos")
    public List<EjecutivoSeguro> activosPorSeguro(@PathVariable Long idSeguro) {
        return ejecutivoSeguroService.listarActivosPorSeguro(idSeguro);
    }

    @PostMapping
    public ResponseEntity<EjecutivoSeguro> crear(@RequestBody EjecutivoSeguro ejecutivoSeguro) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ejecutivoSeguroService.guardar(ejecutivoSeguro));
    }

    @PostMapping("/liquidar")
    public ResponseEntity<LiquidacionSeguro> liquidar(@RequestBody LiquidacionSeguro liquidacion) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(liquidacionSeguroService.ejecutar(liquidacion));
    }
}
