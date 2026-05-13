package com.prestaciones.controller;

import com.prestaciones.model.LiquidacionIsapre;
import com.prestaciones.service.LiquidacionIsapreService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/liquidaciones-isapre")
public class LiquidacionIsapreController {

    private final LiquidacionIsapreService liquidacionIsapreService;

    public LiquidacionIsapreController(LiquidacionIsapreService liquidacionIsapreService) {
        this.liquidacionIsapreService = liquidacionIsapreService;
    }

    @GetMapping("/cuenta/{idCuenta}")
    public List<LiquidacionIsapre> listarPorCuenta(@PathVariable Long idCuenta) {
        return liquidacionIsapreService.listarPorCuenta(idCuenta);
    }

    @PostMapping
    public ResponseEntity<LiquidacionIsapre> ejecutar(@RequestBody LiquidacionIsapre liquidacion) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(liquidacionIsapreService.ejecutar(liquidacion));
    }
}
