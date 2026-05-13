package com.prestaciones.controller;

import com.prestaciones.model.LiquidacionSeguro;
import com.prestaciones.service.LiquidacionSeguroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/liquidaciones-seguro")
public class LiquidacionSeguroController {

    private final LiquidacionSeguroService liquidacionSeguroService;

    public LiquidacionSeguroController(LiquidacionSeguroService liquidacionSeguroService) {
        this.liquidacionSeguroService = liquidacionSeguroService;
    }

    @GetMapping("/cuenta/{idCuenta}")
    public List<LiquidacionSeguro> listarPorCuenta(@PathVariable Long idCuenta) {
        return liquidacionSeguroService.listarPorCuenta(idCuenta);
    }

    @PostMapping
    public ResponseEntity<LiquidacionSeguro> ejecutar(@RequestBody LiquidacionSeguro liquidacion) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(liquidacionSeguroService.ejecutar(liquidacion));
    }
}
